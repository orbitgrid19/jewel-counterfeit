package com.tulmade7.gifwop.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.CaseOutcome
import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.domain.model.CaseState
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.Verdict
import com.tulmade7.gifwop.domain.repository.StatsRepository
import com.tulmade7.gifwop.domain.usecase.EvaluateVerdictUseCase
import com.tulmade7.gifwop.domain.usecase.GenerateCaseUseCase
import com.tulmade7.gifwop.domain.usecase.ResolveRankUseCase
import com.tulmade7.gifwop.domain.usecase.RunInstrumentUseCase
import com.tulmade7.gifwop.domain.usecase.ScoreCaseUseCase
import com.tulmade7.gifwop.domain.usecase.ShortlistMaterialsUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class GameViewModel(
    private val stats: StatsRepository,
    private val generateCase: GenerateCaseUseCase,
    private val runInstrument: RunInstrumentUseCase,
    private val evaluateVerdict: EvaluateVerdictUseCase,
    private val shortlist: ShortlistMaterialsUseCase,
    private val scoreCase: ScoreCaseUseCase,
    private val resolveRank: ResolveRankUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _events = Channel<CaseResult>(Channel.BUFFERED)
    val events: Flow<CaseResult> = _events.receiveAsFlow()

    private var testJob: Job? = null
    private var feedbackJob: Job? = null
    private var closeJob: Job? = null
    private var startedAttempt = -1
    private var bestStreak = 0
    private var caseSeed = 0

    fun ensureCase(caseIndex: Int, attempt: Int) {
        if (startedAttempt == attempt && _state.value.ready) return
        startedAttempt = attempt
        testJob?.cancel()
        feedbackJob?.cancel()
        closeJob?.cancel()
        bestStreak = 0
        viewModelScope.launch {
            val rank = resolveRank(stats.load().casesCleared)
            val case = generateCase(caseIndex, attempt, rank)
            caseSeed = case.seed
            _state.value = GameUiState(
                ready = true,
                caseIndex = case.caseIndex,
                rank = case.rank,
                samples = case.samples,
                selected = 0,
                instrument = autoInstrument(case.samples.firstOrNull(), case.chargesLeft),
                chargesLeft = case.chargesLeft,
                sealsLeft = case.sealsLeft,
                score = 0,
                shortlistCount = shortlist.consistent(emptyList()).size
            )
        }
    }

    fun selectSample(index: Int) {
        val sample = _state.value.samples.getOrNull(index) ?: return
        _state.update {
            it.copy(
                selected = index,
                instrument = autoInstrument(sample, it.chargesLeft),
                shortlistCount = shortlist.consistent(sample.readings).size
            )
        }
    }

    fun selectInstrument(instrument: Instrument) {
        val state = _state.value
        if (state.closed || state.testing || state.chargesLeft <= 0) return
        val sample = state.current ?: return
        if (sample.resolved || sample.hasReading(instrument)) return
        _state.update {
            it.copy(instrument = if (it.instrument == instrument) null else instrument)
        }
    }

    fun runTest() {
        val state = _state.value
        val instrument = state.instrument ?: return
        val sample = state.current ?: return
        if (state.closed || state.testing || state.chargesLeft <= 0) return
        if (sample.resolved || sample.hasReading(instrument)) return
        val reading = runInstrument(sample, instrument)
        val updated = sample.copy(readings = sample.readings + reading)
        _state.update {
            it.copy(
                samples = it.samples.replaced(it.selected, updated),
                chargesLeft = it.chargesLeft - 1,
                instrument = autoInstrument(updated, it.chargesLeft - 1),
                testing = true,
                shortlistCount = shortlist.consistent(updated.readings).size
            )
        }
        testJob?.cancel()
        testJob = viewModelScope.launch {
            try {
                delay(GameConfig.TEST_ANIM_MS)
            } finally {
                _state.update { it.copy(testing = false) }
            }
        }
    }

    fun toggleCite(readingIndex: Int) {
        val state = _state.value
        val sample = state.current ?: return
        if (state.closed || sample.resolved) return
        val reading = sample.readings.getOrNull(readingIndex) ?: return
        val updated = sample.copy(
            readings = sample.readings.toMutableList().also {
                it[readingIndex] = reading.copy(cited = !reading.cited)
            }
        )
        _state.update { it.copy(samples = it.samples.replaced(it.selected, updated)) }
    }

    fun fileVerdict(verdict: Verdict) {
        val state = _state.value
        val sample = state.current ?: return
        if (state.closed || state.testing || sample.resolved) return
        val outcome = evaluateVerdict(sample, verdict, state.streak)
        val updated = sample.copy(
            verdict = verdict,
            correct = outcome.correct,
            evidenced = outcome.evidenced,
            points = outcome.points
        )
        if (outcome.streak > bestStreak) bestStreak = outcome.streak
        val samples = state.samples.replaced(state.selected, updated)
        val sealsLeft = if (outcome.correct) state.sealsLeft else state.sealsLeft - 1
        val nextIndex = samples.indexOfFirst { !it.resolved }
        val finished = sealsLeft <= 0 || samples.all { it.resolved }
        _state.update {
            it.copy(
                samples = samples,
                sealsLeft = sealsLeft,
                score = it.score + outcome.points,
                streak = outcome.streak,
                multiplier = outcome.multiplier,
                instrument = autoInstrument(
                    samples.getOrNull(if (!finished && nextIndex >= 0) nextIndex else it.selected),
                    it.chargesLeft
                ),
                selected = if (!finished && nextIndex >= 0) nextIndex else it.selected,
                shortlistCount = shortlist.consistent(
                    samples.getOrNull(if (!finished && nextIndex >= 0) nextIndex else it.selected)
                        ?.readings.orEmpty()
                ).size,
                feedback = if (outcome.correct) VerdictFeedback.CORRECT else VerdictFeedback.WRONG,
                closed = finished
            )
        }
        feedbackJob?.cancel()
        feedbackJob = viewModelScope.launch {
            delay(GameConfig.VERDICT_FEEDBACK_MS)
            _state.update { it.copy(feedback = null) }
        }
        if (finished) closeCase()
    }

    private fun closeCase() {
        closeJob?.cancel()
        closeJob = viewModelScope.launch {
            delay(GameConfig.CASE_CLOSE_DELAY_MS)
            val current = _state.value
            val saved = stats.load()
            val case = CaseState(
                caseIndex = current.caseIndex,
                seed = caseSeed,
                rank = current.rank,
                samples = current.samples,
                chargesLeft = current.chargesLeft,
                sealsLeft = current.sealsLeft,
                score = current.score,
                streak = current.streak
            )
            val result = scoreCase(case, bestStreak, saved.bestScore)
            val cleared = if (result.outcome == CaseOutcome.REVOKED) 0 else 1
            val casesCleared = saved.casesCleared + cleared
            stats.save(
                saved.copy(
                    bestScore = maxOf(saved.bestScore, result.score),
                    casesCleared = casesCleared,
                    lifetimeCorrect = saved.lifetimeCorrect + result.correct,
                    lifetimeVerdicts = saved.lifetimeVerdicts + current.filed,
                    bestStreak = maxOf(saved.bestStreak, bestStreak),
                    rankOrdinal = resolveRank(casesCleared).ordinal
                )
            )
            startedAttempt = -1
            _events.send(result)
        }
    }

    fun pause() {
        if (_state.value.closed) return
        testJob?.cancel()
        _state.update { it.copy(paused = true, testing = false) }
    }

    fun resume() {
        _state.update { it.copy(paused = false) }
    }

    fun pauseLoop() {
        testJob?.cancel()
    }

    fun abandon() {
        testJob?.cancel()
        feedbackJob?.cancel()
        closeJob?.cancel()
        startedAttempt = -1
        _state.value = GameUiState()
    }

    private fun autoInstrument(sample: GemSample?, chargesLeft: Int): Instrument? {
        if (sample == null || sample.resolved || chargesLeft <= 0) return null
        return Instrument.entries.firstOrNull { !sample.hasReading(it) }
    }

    private fun List<GemSample>.replaced(index: Int, sample: GemSample): List<GemSample> =
        mapIndexed { position, existing -> if (position == index) sample else existing }
}
