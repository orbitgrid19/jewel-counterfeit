package com.tulmade7.gifwop.data.local

import android.content.Context
import android.content.SharedPreferences
import com.tulmade7.gifwop.domain.model.PlayerStats

class StatsPreferences(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(STORE, Context.MODE_PRIVATE)

    fun read(): PlayerStats = PlayerStats(
        bestScore = prefs.getInt(KEY_BEST_SCORE, 0),
        casesCleared = prefs.getInt(KEY_CASES_CLEARED, 0),
        lifetimeCorrect = prefs.getInt(KEY_CORRECT, 0),
        lifetimeVerdicts = prefs.getInt(KEY_VERDICTS, 0),
        bestStreak = prefs.getInt(KEY_BEST_STREAK, 0),
        rankOrdinal = prefs.getInt(KEY_RANK, 0)
    )

    fun write(stats: PlayerStats) {
        prefs.edit()
            .putInt(KEY_BEST_SCORE, stats.bestScore)
            .putInt(KEY_CASES_CLEARED, stats.casesCleared)
            .putInt(KEY_CORRECT, stats.lifetimeCorrect)
            .putInt(KEY_VERDICTS, stats.lifetimeVerdicts)
            .putInt(KEY_BEST_STREAK, stats.bestStreak)
            .putInt(KEY_RANK, stats.rankOrdinal)
            .apply()
    }

    private companion object {
        const val STORE = "jewel_counterfeit_assay"
        const val KEY_BEST_SCORE = "best_score"
        const val KEY_CASES_CLEARED = "cases_cleared"
        const val KEY_CORRECT = "lifetime_correct_verdicts"
        const val KEY_VERDICTS = "lifetime_verdicts"
        const val KEY_BEST_STREAK = "best_streak"
        const val KEY_RANK = "rank_ordinal"
    }
}
