package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.domain.model.GemMaterial
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.Reading

data class CatalogVerdictRow(
    val material: GemMaterial,
    val consistent: Boolean,
    val ruledOutBy: Instrument?
)

class ShortlistMaterialsUseCase(private val catalog: List<GemMaterial>) {

    fun rows(readings: List<Reading>): List<CatalogVerdictRow> = catalog.map { material ->
        val breaker = readings.firstOrNull { material.bandFor(it.instrument) != it.band }
        CatalogVerdictRow(material, breaker == null, breaker?.instrument)
    }

    fun consistent(readings: List<Reading>): List<MaterialId> =
        rows(readings).filter { it.consistent }.map { it.material.id }
}
