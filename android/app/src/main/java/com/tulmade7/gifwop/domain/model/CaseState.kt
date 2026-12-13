package com.tulmade7.gifwop.domain.model

import com.tulmade7.gifwop.core.config.GameConfig

enum class Verdict { GENUINE, FAKE }

enum class CaseOutcome { SEALED, FILED, REVOKED }

enum class Rank(val charges: Int) {
    APPRENTICE(GameConfig.CHARGES_APPRENTICE),
    APPRAISER(GameConfig.CHARGES_APPRAISER),
    COURT_ASSAYER(GameConfig.CHARGES_COURT_ASSAYER)
}

data class Reading(
    val instrument: Instrument,
    val band: Int,
    val cited: Boolean = false
)

data class GemSample(
    val slot: Int,
    val claimed: MaterialId,
    val actual: MaterialId,
    val clue: Clue,
    val readings: List<Reading> = emptyList(),
    val verdict: Verdict? = null,
    val correct: Boolean = false,
    val evidenced: Boolean = false,
    val points: Int = 0
) {
    val counterfeit: Boolean get() = claimed != actual
    val resolved: Boolean get() = verdict != null
    fun hasReading(instrument: Instrument): Boolean = readings.any { it.instrument == instrument }
}

data class CaseState(
    val caseIndex: Int,
    val seed: Int,
    val rank: Rank,
    val samples: List<GemSample>,
    val chargesLeft: Int,
    val sealsLeft: Int = GameConfig.CREDIBILITY_SEALS,
    val score: Int = 0,
    val streak: Int = 0
)

data class VerdictRow(
    val slot: Int,
    val claimed: MaterialId,
    val actual: MaterialId,
    val verdict: Verdict?,
    val correct: Boolean,
    val evidenced: Boolean,
    val points: Int
)

data class CaseResult(
    val caseIndex: Int,
    val outcome: CaseOutcome,
    val score: Int,
    val correct: Int,
    val total: Int,
    val chargesSaved: Int,
    val chargeBonus: Int,
    val perfectBonus: Int,
    val bestStreak: Int,
    val newRecord: Boolean,
    val rows: List<VerdictRow>
)

data class PlayerStats(
    val bestScore: Int = 0,
    val casesCleared: Int = 0,
    val lifetimeCorrect: Int = 0,
    val lifetimeVerdicts: Int = 0,
    val bestStreak: Int = 0,
    val rankOrdinal: Int = 0
)
