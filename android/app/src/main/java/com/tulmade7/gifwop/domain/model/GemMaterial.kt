package com.tulmade7.gifwop.domain.model

enum class MaterialId {
    DIAMOND,
    MOISSANITE,
    CUBIC_ZIRCONIA,
    AMETHYST,
    RUBY,
    RED_SPINEL,
    ALMANDINE_GARNET,
    EMERALD,
    PERIDOT,
    GREEN_PASTE_GLASS,
    SAPPHIRE,
    BLUE_TOPAZ,
    NATURAL_PEARL,
    IMITATION_PEARL
}

enum class WeightBand { LIGHT, MEDIUM, MEDIUM_HEAVY, HEAVY, VERY_HEAVY }

enum class ScratchBand { SOFT, FIRM, HARD, SUPREME }

enum class OpticBand { SINGLY, DOUBLY, AGGREGATE }

enum class Instrument { WEIGH, SCRATCH, POLARIZE }

data class GemMaterial(
    val id: MaterialId,
    val specificGravity: Double,
    val hardness: Double,
    val weight: WeightBand,
    val scratch: ScratchBand,
    val optic: OpticBand,
    val slot: Int
) {
    fun bandFor(instrument: Instrument): Int = when (instrument) {
        Instrument.WEIGH -> weight.ordinal
        Instrument.SCRATCH -> scratch.ordinal
        Instrument.POLARIZE -> optic.ordinal
    }

    fun differingBands(other: GemMaterial): Int {
        var count = 0
        if (weight != other.weight) count += 1
        if (scratch != other.scratch) count += 1
        if (optic != other.optic) count += 1
        return count
    }
}

enum class Clue {
    SWIRLED_BUBBLES,
    RAZOR_FACETS,
    SILK_INCLUSIONS,
    JARDIN_FLECKS,
    GLASSY_EVEN,
    BASAL_CLEAVAGE,
    EVEN_COLOUR,
    NATURAL_WEAR
}

data class SubstitutionPair(
    val claimed: MaterialId,
    val actual: MaterialId,
    val differingBands: Int
)
