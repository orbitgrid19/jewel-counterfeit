package com.tulmade7.gifwop.presentation.menu

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.Rank

data class MenuUiState(
    val bestScore: Int = 0,
    val casesCleared: Int = 0,
    val accuracy: Int = 0,
    val hasRecord: Boolean = false,
    val rank: Rank = Rank.APPRENTICE,
    val casesToNextRank: Int = GameConfig.RANK_APPRAISER_AT,
    val charges: Int = GameConfig.CHARGES_APPRENTICE
)
