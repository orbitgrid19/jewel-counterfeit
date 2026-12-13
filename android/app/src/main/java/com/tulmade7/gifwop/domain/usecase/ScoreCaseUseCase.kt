package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.CaseOutcome
import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.domain.model.CaseState
import com.tulmade7.gifwop.domain.model.VerdictRow

class ScoreCaseUseCase {

    operator fun invoke(state: CaseState, bestStreak: Int, previousBest: Int): CaseResult {
        val revoked = state.sealsLeft <= 0
        val filed = state.samples.filter { it.resolved }
        val correct = filed.count { it.correct }
        val perfect = !revoked &&
            filed.size == GameConfig.SAMPLES_PER_CASE &&
            correct == GameConfig.SAMPLES_PER_CASE
        val chargeBonus = if (revoked) 0 else state.chargesLeft * GameConfig.CHARGE_BONUS
        val perfectBonus = if (perfect) GameConfig.PERFECT_CASE_BONUS else 0
        val total = state.score + chargeBonus + perfectBonus
        val outcome = when {
            revoked -> CaseOutcome.REVOKED
            perfect -> CaseOutcome.SEALED
            else -> CaseOutcome.FILED
        }
        return CaseResult(
            caseIndex = state.caseIndex,
            outcome = outcome,
            score = total,
            correct = correct,
            total = state.samples.size,
            chargesSaved = if (revoked) 0 else state.chargesLeft,
            chargeBonus = chargeBonus,
            perfectBonus = perfectBonus,
            bestStreak = bestStreak,
            newRecord = total > previousBest,
            rows = state.samples.map {
                VerdictRow(
                    slot = it.slot,
                    claimed = it.claimed,
                    actual = it.actual,
                    verdict = it.verdict,
                    correct = it.correct,
                    evidenced = it.evidenced,
                    points = it.points
                )
            }
        )
    }
}
