package com.tulmade7.gifwop.core.navigation

import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.domain.model.Reading

sealed interface Screen {
    data object Splash : Screen
    data object Menu : Screen
    data class Game(val caseIndex: Int, val attempt: Int) : Screen
    data class GameOver(val result: CaseResult) : Screen
    data class Catalog(
        val rulesTab: Boolean,
        val fromBench: Boolean,
        val readings: List<Reading>
    ) : Screen
}
