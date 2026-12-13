package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.GemMaterial
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.Verdict
import kotlin.math.roundToInt

data class VerdictOutcome(
    val correct: Boolean,
    val evidenced: Boolean,
    val points: Int,
    val streak: Int,
    val multiplier: Float
)

class EvaluateVerdictUseCase(catalog: List<GemMaterial>) {

    private val byId: Map<MaterialId, GemMaterial> = catalog.associateBy { it.id }

    operator fun invoke(sample: GemSample, verdict: Verdict, streak: Int): VerdictOutcome {
        val correct = (verdict == Verdict.FAKE) == sample.counterfeit
        val evidenced = correct && isEvidenced(sample, verdict)
        val nextStreak = when {
            !correct -> 0
            evidenced -> streak + 1
            else -> streak
        }
        val multiplier = multiplierFor(nextStreak)
        val base = when {
            !correct -> 0
            evidenced -> GameConfig.POINTS_EVIDENCED
            else -> GameConfig.POINTS_PLAIN
        }
        return VerdictOutcome(
            correct = correct,
            evidenced = evidenced,
            points = (base * multiplier).roundToInt(),
            streak = nextStreak,
            multiplier = multiplier
        )
    }

    private fun isEvidenced(sample: GemSample, verdict: Verdict): Boolean {
        val claimed = byId.getValue(sample.claimed)
        val cited = sample.readings.filter { it.cited }
        if (cited.isEmpty()) return false
        return when (verdict) {
            Verdict.FAKE -> cited.any { claimed.bandFor(it.instrument) != it.band }
            Verdict.GENUINE -> sample.readings.all { claimed.bandFor(it.instrument) == it.band }
        }
    }

    fun multiplierFor(streak: Int): Float = when {
        streak >= GameConfig.STREAK_X200_AT -> 2.0f
        streak >= GameConfig.STREAK_X150_AT -> 1.5f
        streak >= GameConfig.STREAK_X125_AT -> 1.25f
        else -> 1.0f
    }
}
