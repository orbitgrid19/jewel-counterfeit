package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.CaseState
import com.tulmade7.gifwop.domain.model.Clue
import com.tulmade7.gifwop.domain.model.GemMaterial
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.Rank
import com.tulmade7.gifwop.domain.model.SubstitutionPair
import kotlin.random.Random

class GenerateCaseUseCase(
    private val catalog: List<GemMaterial>,
    private val substitutions: List<SubstitutionPair>,
    private val clues: Map<MaterialId, List<Clue>>,
    private val fallback: List<GemSample>
) {

    private val byId: Map<MaterialId, GemMaterial> = catalog.associateBy { it.id }

    private val families: List<List<MaterialId>> = (1..GameConfig.SAMPLES_PER_CASE).map { slot ->
        catalog.filter { it.slot == slot }.map { it.id }
    }

    operator fun invoke(caseIndex: Int, attempt: Int, rank: Rank): CaseState {
        val seed = caseIndex * GameConfig.SEED_PRIME_A xor (attempt * GameConfig.SEED_PRIME_B)
        val random = Random(seed)
        val charges = rank.charges
        repeat(GameConfig.MAX_GENERATION_ATTEMPTS) {
            val drawn = draw(random, rank, charges)
            if (drawn != null) {
                return CaseState(caseIndex, seed, rank, drawn, charges)
            }
        }
        return CaseState(caseIndex, seed, rank, fallbackSamples(random), charges)
    }

    private fun draw(random: Random, rank: Rank, charges: Int): List<GemSample>? {
        val fakeCount = random.nextInt(GameConfig.COUNTERFEITS_MIN, GameConfig.COUNTERFEITS_MAX + 1)
        if (fakeCount > charges - 2) return null
        val slots = (1..GameConfig.SAMPLES_PER_CASE).toList()
        val sharp = slots.filter { slot -> pairsFor(slot).any { it.differingBands == 1 } }
        val blunt = slots - sharp.toSet()
        val ordered = when (rank) {
            Rank.APPRENTICE -> slots.shuffled(random)
            Rank.APPRAISER -> {
                val lead = sharp.shuffled(random).take(1)
                lead + (slots - lead.toSet()).shuffled(random)
            }
            Rank.COURT_ASSAYER -> sharp.shuffled(random) + blunt.shuffled(random)
        }
        val fakeSlots = ordered.take(fakeCount).toSet()
        val samples = mutableListOf<GemSample>()
        var sharpCount = 0
        var bluntCount = 0
        for (slot in slots) {
            val family = families[slot - 1]
            if (slot in fakeSlots) {
                val pool = pairsFor(slot).filter { allowed(it, rank) }
                if (pool.isEmpty()) return null
                val preferred = pool.filter { it.differingBands == 1 }
                val chosen = when {
                    rank == Rank.COURT_ASSAYER && preferred.isNotEmpty() -> preferred.random(random)
                    else -> pool.random(random)
                }
                if (chosen.differingBands == 1) sharpCount += 1 else bluntCount += 1
                samples += GemSample(
                    slot = slot,
                    claimed = chosen.claimed,
                    actual = chosen.actual,
                    clue = clueFor(chosen.actual, random)
                )
            } else {
                val claimed = family.random(random)
                samples += GemSample(
                    slot = slot,
                    claimed = claimed,
                    actual = claimed,
                    clue = clueFor(claimed, random)
                )
            }
        }
        if (!solvable(samples, rank, sharpCount, bluntCount)) return null
        return samples.shuffled(random)
    }

    private fun pairsFor(slot: Int): List<SubstitutionPair> =
        substitutions.filter { byId.getValue(it.claimed).slot == slot }

    private fun allowed(pair: SubstitutionPair, rank: Rank): Boolean = when (rank) {
        Rank.APPRENTICE -> pair.differingBands >= 2
        else -> pair.differingBands >= 1
    }

    private fun solvable(
        samples: List<GemSample>,
        rank: Rank,
        sharpCount: Int,
        bluntCount: Int
    ): Boolean {
        if (samples.size != GameConfig.SAMPLES_PER_CASE) return false
        if (samples.map { it.claimed }.toSet().size != samples.size) return false
        val fakes = samples.filter { it.counterfeit }
        if (fakes.size < GameConfig.COUNTERFEITS_MIN) return false
        val separable = fakes.all {
            byId.getValue(it.claimed).differingBands(byId.getValue(it.actual)) >= 1
        }
        if (!separable) return false
        return when (rank) {
            Rank.APPRENTICE -> sharpCount == 0
            Rank.APPRAISER -> sharpCount >= 1
            Rank.COURT_ASSAYER -> sharpCount > bluntCount
        }
    }

    private fun clueFor(id: MaterialId, random: Random): Clue {
        val pool = clues[id].orEmpty()
        if (pool.isEmpty()) return Clue.EVEN_COLOUR
        return pool.random(random)
    }

    private fun fallbackSamples(random: Random): List<GemSample> =
        fallback.map { it.copy(clue = clueFor(it.actual, random)) }
}
