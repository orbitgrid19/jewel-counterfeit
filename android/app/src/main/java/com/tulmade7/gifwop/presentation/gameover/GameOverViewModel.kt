package com.tulmade7.gifwop.presentation.gameover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tulmade7.gifwop.domain.model.Rank
import com.tulmade7.gifwop.domain.repository.StatsRepository
import com.tulmade7.gifwop.domain.usecase.ResolveRankUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class GameOverUiState(
    val bestScore: Int = 0,
    val casesCleared: Int = 0,
    val rank: Rank = Rank.APPRENTICE,
    val casesToNextRank: Int = 0
)

class GameOverViewModel(
    private val stats: StatsRepository,
    private val resolveRank: ResolveRankUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(GameOverUiState())
    val state: StateFlow<GameOverUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val saved = stats.load()
            _state.update {
                it.copy(
                    bestScore = saved.bestScore,
                    casesCleared = saved.casesCleared,
                    rank = resolveRank(saved.casesCleared),
                    casesToNextRank = resolveRank.nextThreshold(saved.casesCleared)
                )
            }
        }
    }
}
