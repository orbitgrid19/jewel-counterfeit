package com.tulmade7.gifwop.data.sample

import com.tulmade7.gifwop.domain.model.Clue
import com.tulmade7.gifwop.domain.model.GemMaterial
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.OpticBand
import com.tulmade7.gifwop.domain.model.ScratchBand
import com.tulmade7.gifwop.domain.model.SubstitutionPair
import com.tulmade7.gifwop.domain.model.WeightBand

object SampleData {

    val CATALOG: List<GemMaterial> = listOf(
        GemMaterial(MaterialId.DIAMOND, 3.52, 10.0, WeightBand.MEDIUM_HEAVY, ScratchBand.SUPREME, OpticBand.SINGLY, 1),
        GemMaterial(MaterialId.MOISSANITE, 3.21, 9.25, WeightBand.MEDIUM, ScratchBand.HARD, OpticBand.DOUBLY, 1),
        GemMaterial(MaterialId.CUBIC_ZIRCONIA, 5.70, 8.5, WeightBand.VERY_HEAVY, ScratchBand.HARD, OpticBand.SINGLY, 1),
        GemMaterial(MaterialId.AMETHYST, 2.65, 7.0, WeightBand.MEDIUM, ScratchBand.FIRM, OpticBand.DOUBLY, 1),
        GemMaterial(MaterialId.RUBY, 4.00, 9.0, WeightBand.HEAVY, ScratchBand.HARD, OpticBand.DOUBLY, 2),
        GemMaterial(MaterialId.RED_SPINEL, 3.60, 8.0, WeightBand.MEDIUM_HEAVY, ScratchBand.HARD, OpticBand.SINGLY, 2),
        GemMaterial(MaterialId.ALMANDINE_GARNET, 3.90, 7.25, WeightBand.HEAVY, ScratchBand.FIRM, OpticBand.SINGLY, 2),
        GemMaterial(MaterialId.EMERALD, 2.72, 7.5, WeightBand.MEDIUM, ScratchBand.FIRM, OpticBand.DOUBLY, 3),
        GemMaterial(MaterialId.PERIDOT, 3.34, 6.75, WeightBand.MEDIUM_HEAVY, ScratchBand.FIRM, OpticBand.DOUBLY, 3),
        GemMaterial(MaterialId.GREEN_PASTE_GLASS, 2.45, 5.5, WeightBand.LIGHT, ScratchBand.SOFT, OpticBand.SINGLY, 3),
        GemMaterial(MaterialId.SAPPHIRE, 4.00, 9.0, WeightBand.HEAVY, ScratchBand.HARD, OpticBand.DOUBLY, 4),
        GemMaterial(MaterialId.BLUE_TOPAZ, 3.55, 8.0, WeightBand.MEDIUM_HEAVY, ScratchBand.HARD, OpticBand.DOUBLY, 4),
        GemMaterial(MaterialId.NATURAL_PEARL, 2.70, 3.0, WeightBand.MEDIUM, ScratchBand.SOFT, OpticBand.AGGREGATE, 5),
        GemMaterial(MaterialId.IMITATION_PEARL, 2.40, 5.5, WeightBand.LIGHT, ScratchBand.SOFT, OpticBand.SINGLY, 5)
    )

    private val BY_ID: Map<MaterialId, GemMaterial> = CATALOG.associateBy { it.id }

    fun material(id: MaterialId): GemMaterial = BY_ID.getValue(id)

    val SLOT_FAMILIES: List<List<MaterialId>> = (1..5).map { slot ->
        CATALOG.filter { it.slot == slot }.map { it.id }
    }

    val SUBSTITUTIONS: List<SubstitutionPair> = listOf(
        pair(MaterialId.SAPPHIRE, MaterialId.BLUE_TOPAZ),
        pair(MaterialId.BLUE_TOPAZ, MaterialId.SAPPHIRE),
        pair(MaterialId.EMERALD, MaterialId.PERIDOT),
        pair(MaterialId.MOISSANITE, MaterialId.AMETHYST),
        pair(MaterialId.AMETHYST, MaterialId.MOISSANITE),
        pair(MaterialId.RUBY, MaterialId.RED_SPINEL),
        pair(MaterialId.RUBY, MaterialId.ALMANDINE_GARNET),
        pair(MaterialId.RED_SPINEL, MaterialId.ALMANDINE_GARNET),
        pair(MaterialId.DIAMOND, MaterialId.CUBIC_ZIRCONIA),
        pair(MaterialId.MOISSANITE, MaterialId.CUBIC_ZIRCONIA),
        pair(MaterialId.NATURAL_PEARL, MaterialId.IMITATION_PEARL),
        pair(MaterialId.IMITATION_PEARL, MaterialId.NATURAL_PEARL),
        pair(MaterialId.DIAMOND, MaterialId.MOISSANITE),
        pair(MaterialId.EMERALD, MaterialId.GREEN_PASTE_GLASS),
        pair(MaterialId.PERIDOT, MaterialId.GREEN_PASTE_GLASS)
    )

    private fun pair(claimed: MaterialId, actual: MaterialId): SubstitutionPair =
        SubstitutionPair(claimed, actual, material(claimed).differingBands(material(actual)))

    val CLUES: Map<MaterialId, List<Clue>> = mapOf(
        MaterialId.DIAMOND to listOf(Clue.RAZOR_FACETS, Clue.EVEN_COLOUR),
        MaterialId.MOISSANITE to listOf(Clue.RAZOR_FACETS, Clue.GLASSY_EVEN),
        MaterialId.CUBIC_ZIRCONIA to listOf(Clue.GLASSY_EVEN, Clue.SWIRLED_BUBBLES),
        MaterialId.AMETHYST to listOf(Clue.EVEN_COLOUR, Clue.JARDIN_FLECKS),
        MaterialId.RUBY to listOf(Clue.SILK_INCLUSIONS, Clue.NATURAL_WEAR),
        MaterialId.RED_SPINEL to listOf(Clue.EVEN_COLOUR, Clue.RAZOR_FACETS),
        MaterialId.ALMANDINE_GARNET to listOf(Clue.BASAL_CLEAVAGE, Clue.NATURAL_WEAR),
        MaterialId.EMERALD to listOf(Clue.JARDIN_FLECKS, Clue.NATURAL_WEAR),
        MaterialId.PERIDOT to listOf(Clue.JARDIN_FLECKS, Clue.BASAL_CLEAVAGE),
        MaterialId.GREEN_PASTE_GLASS to listOf(Clue.SWIRLED_BUBBLES, Clue.GLASSY_EVEN),
        MaterialId.SAPPHIRE to listOf(Clue.SILK_INCLUSIONS, Clue.NATURAL_WEAR),
        MaterialId.BLUE_TOPAZ to listOf(Clue.BASAL_CLEAVAGE, Clue.RAZOR_FACETS),
        MaterialId.NATURAL_PEARL to listOf(Clue.NATURAL_WEAR, Clue.SILK_INCLUSIONS),
        MaterialId.IMITATION_PEARL to listOf(Clue.SWIRLED_BUBBLES, Clue.GLASSY_EVEN)
    )

    val FALLBACK_SAMPLES: List<GemSample> = listOf(
        GemSample(1, MaterialId.DIAMOND, MaterialId.CUBIC_ZIRCONIA, Clue.GLASSY_EVEN),
        GemSample(2, MaterialId.RUBY, MaterialId.RUBY, Clue.SILK_INCLUSIONS),
        GemSample(3, MaterialId.EMERALD, MaterialId.PERIDOT, Clue.JARDIN_FLECKS),
        GemSample(4, MaterialId.SAPPHIRE, MaterialId.SAPPHIRE, Clue.NATURAL_WEAR),
        GemSample(5, MaterialId.NATURAL_PEARL, MaterialId.IMITATION_PEARL, Clue.SWIRLED_BUBBLES)
    )
}
