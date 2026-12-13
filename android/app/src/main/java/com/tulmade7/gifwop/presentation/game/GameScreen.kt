package com.tulmade7.gifwop.presentation.game

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.SurfaceBench
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.theme.VelvetWarm
import com.tulmade7.gifwop.core.ui.BenchBackground
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.core.ui.GlyphButton
import com.tulmade7.gifwop.core.ui.PrimaryButton
import com.tulmade7.gifwop.core.ui.StatCard
import com.tulmade7.gifwop.core.ui.formatMultiplier
import com.tulmade7.gifwop.core.ui.formatPoints
import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.Reading
import com.tulmade7.gifwop.domain.model.Verdict
import com.tulmade7.gifwop.presentation.app.rankLabel

@Composable
fun GameScreen(
    caseIndex: Int,
    attempt: Int,
    onCaseClosed: (CaseResult) -> Unit,
    onShortlist: (List<Reading>) -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: GameViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    val resolvedLabel = stringResource(R.string.cd_sample_resolved)
    val pendingLabel = stringResource(R.string.cd_sample_pending)

    LaunchedEffect(attempt) {
        viewModel.ensureCase(caseIndex, attempt)
    }
    LaunchedEffect(Unit) {
        viewModel.events.collect { result -> onCaseClosed(result) }
    }
    DisposableEffect(Unit) {
        onDispose { viewModel.pauseLoop() }
    }
    BackHandler {
        if (state.paused) viewModel.resume() else viewModel.pause()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BenchBackground(
            overlay = listOf(
                BenchBlack.copy(alpha = 0.90f),
                VelvetWarm.copy(alpha = 0.80f),
                BenchBlack.copy(alpha = 0.95f)
            )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            BenchHeader(
                caseIndex = state.caseIndex,
                rankLine = rankLabel(state.rank),
                position = state.selected + 1,
                total = state.samples.size,
                onHome = { viewModel.pause() },
                onPause = { viewModel.pause() }
            )
            Spacer(modifier = Modifier.height(6.dp))
            CredibilityStrip(sealsLeft = state.sealsLeft)
            Spacer(modifier = Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            ) {
                SampleStrip(
                    samples = state.samples,
                    selected = state.selected,
                    stateLabel = { if (it.resolved) resolvedLabel else pendingLabel },
                    onSelect = { index -> viewModel.selectSample(index) },
                    modifier = Modifier.widthIn(max = 360.dp)
                )
                Spacer(modifier = Modifier.height(10.dp))
                val sample = state.current
                if (sample != null) {
                    Box(modifier = Modifier.weight(1f)) {
                        SampleCard(
                            sample = sample,
                            onCite = { index -> viewModel.toggleCite(index) },
                            modifier = Modifier
                                .widthIn(max = 360.dp)
                                .fillMaxHeight()
                        )
                        if (state.feedback != null) {
                            Spacer(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        if (state.feedback == VerdictFeedback.CORRECT) {
                                            BrassGold.copy(alpha = 0.16f)
                                        } else {
                                            FakeRed.copy(alpha = 0.22f)
                                        },
                                        RoundedCornerShape(16.dp)
                                    )
                            )
                        }
                    }
                    ShortlistBar(
                        count = state.shortlistCount,
                        onOpen = { onShortlist(sample.readings) }
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        contentAlignment = Alignment.Center
                    ) {
                        LinearProgressIndicator(color = BrassGold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            InstrumentStrip(
                charges = state.chargesLeft,
                score = state.score,
                multiplier = state.multiplier,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            ControlsBlock(
                state = state,
                onSelectInstrument = { viewModel.selectInstrument(it) },
                onRunTest = { viewModel.runTest() },
                onVerdict = { viewModel.fileVerdict(it) }
            )
        }
        if (state.paused) {
            PauseOverlay(
                filed = state.filed,
                chargesLeft = state.chargesLeft,
                sealsLeft = state.sealsLeft,
                onResume = { viewModel.resume() },
                onMenu = {
                    viewModel.abandon()
                    onMenu()
                }
            )
        }
    }
}

@Composable
private fun BenchHeader(
    caseIndex: Int,
    rankLine: String,
    position: Int,
    total: Int,
    onHome: () -> Unit,
    onPause: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(SurfaceBench.copy(alpha = 0.86f))
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        GlyphButton(
            drawableId = R.drawable.icon_home,
            label = stringResource(R.string.cd_home),
            onClick = onHome
        )
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = stringResource(R.string.header_case, caseIndex, rankLine),
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Text(
                text = stringResource(R.string.header_sample, position, total),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                maxLines = 1
            )
        }
        GlyphButton(
            drawableId = R.drawable.icon_pause,
            label = stringResource(R.string.cd_pause),
            onClick = onPause
        )
    }
}

@Composable
private fun ShortlistBar(count: Int, onOpen: () -> Unit) {
    Surface(
        onClick = onOpen,
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 360.dp)
            .height(48.dp),
        shape = RoundedCornerShape(10.dp),
        color = BenchBlack.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, Hairline)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = stringResource(R.string.shortlist_label),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            Text(
                text = stringResource(R.string.shortlist_count, count),
                style = MaterialTheme.typography.labelSmall,
                color = Champagne
            )
        }
    }
}

@Composable
private fun InstrumentStrip(
    charges: Int,
    score: Int,
    multiplier: Float,
    modifier: Modifier = Modifier
) {
    val animatedScore by animateIntAsState(
        targetValue = score,
        animationSpec = tween(500),
        label = "score"
    )
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatCard(
            label = stringResource(R.string.stat_charges),
            value = charges.toString(),
            accent = BrassGold,
            compact = true,
            modifier = Modifier.weight(1f)
        )
        StatCard(
            label = stringResource(R.string.stat_score),
            value = formatPoints(animatedScore),
            accent = Champagne,
            compact = true,
            modifier = Modifier
                .weight(1f)
                .semantics { liveRegion = LiveRegionMode.Polite }
        )
        if (multiplier > 1f) {
            StatCard(
                label = stringResource(R.string.stat_streak),
                value = formatMultiplier(multiplier),
                accent = GenuineGreen,
                compact = true,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ControlsBlock(
    state: GameUiState,
    onSelectInstrument: (Instrument) -> Unit,
    onRunTest: () -> Unit,
    onVerdict: (Verdict) -> Unit
) {
    val sample = state.current
    val chargesLeft = state.chargesLeft
    val fullyTested = sample != null &&
        Instrument.entries.all { sample.hasReading(it) }
    val caption = when {
        state.closed -> stringResource(R.string.caption_case_closed)
        sample != null && sample.resolved -> stringResource(R.string.caption_resolved)
        chargesLeft <= 0 -> stringResource(R.string.caption_no_charges)
        fullyTested -> stringResource(R.string.caption_all_tested)
        state.instrument == null -> stringResource(R.string.caption_select_instrument)
        else -> stringResource(R.string.caption_ready)
    }
    BenchPanel(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        elevation = 20.dp
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            TestRack(
                selected = state.instrument,
                enabledFor = { instrument ->
                    !state.closed &&
                        !state.testing &&
                        chargesLeft > 0 &&
                        sample != null &&
                        !sample.resolved &&
                        !sample.hasReading(instrument)
                },
                onSelect = onSelectInstrument
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = caption,
                style = MaterialTheme.typography.labelSmall,
                color = if (chargesLeft <= 0) FakeRed else TextMuted,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(6.dp))
            PrimaryButton(
                text = stringResource(R.string.cta_go),
                onClick = onRunTest,
                enabled = state.instrument != null && !state.testing && !state.closed,
                height = 56.dp,
                modifier = Modifier.fillMaxWidth()
            )
            if (state.testing) {
                Spacer(modifier = Modifier.height(6.dp))
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp),
                    color = BrassGold,
                    trackColor = Hairline
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            VerdictBar(
                enabled = sample != null && !sample.resolved && !state.testing && !state.closed,
                onVerdict = onVerdict
            )
        }
    }
}
