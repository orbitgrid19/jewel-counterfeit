package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.Rank

class ResolveRankUseCase {

    operator fun invoke(casesCleared: Int): Rank = when {
        casesCleared >= GameConfig.RANK_COURT_ASSAYER_AT -> Rank.COURT_ASSAYER
        casesCleared >= GameConfig.RANK_APPRAISER_AT -> Rank.APPRAISER
        else -> Rank.APPRENTICE
    }

    fun nextThreshold(casesCleared: Int): Int = when {
        casesCleared >= GameConfig.RANK_COURT_ASSAYER_AT -> 0
        casesCleared >= GameConfig.RANK_APPRAISER_AT -> GameConfig.RANK_COURT_ASSAYER_AT - casesCleared
        else -> GameConfig.RANK_APPRAISER_AT - casesCleared
    }
}
