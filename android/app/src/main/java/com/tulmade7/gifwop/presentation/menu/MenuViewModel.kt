package com.tulmade7.gifwop.presentation.menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tulmade7.gifwop.domain.repository.StatsRepository
import com.tulmade7.gifwop.domain.usecase.ResolveRankUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MenuViewModel(
    private val stats: StatsRepository,
    private val resolveRank: ResolveRankUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(MenuUiState())
    val state: StateFlow<MenuUiState> = _state.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            val saved = stats.load()
            val rank = resolveRank(saved.casesCleared)
            val accuracy = if (saved.lifetimeVerdicts > 0) {
                (saved.lifetimeCorrect * 100) / saved.lifetimeVerdicts
            } else {
                0
            }
            _state.update {
                it.copy(
                    bestScore = saved.bestScore,
                    casesCleared = saved.casesCleared,
                    accuracy = accuracy,
                    hasRecord = saved.lifetimeVerdicts > 0,
                    rank = rank,
                    casesToNextRank = resolveRank.nextThreshold(saved.casesCleared),
                    charges = rank.charges
                )
            }
        }
    }
}
