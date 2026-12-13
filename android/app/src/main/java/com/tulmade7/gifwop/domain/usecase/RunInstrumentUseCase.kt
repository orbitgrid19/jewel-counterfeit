package com.tulmade7.gifwop.domain.usecase

import com.tulmade7.gifwop.domain.model.GemMaterial
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.Reading

class RunInstrumentUseCase(catalog: List<GemMaterial>) {

    private val byId: Map<MaterialId, GemMaterial> = catalog.associateBy { it.id }

    operator fun invoke(sample: GemSample, instrument: Instrument): Reading =
        Reading(instrument = instrument, band = byId.getValue(sample.actual).bandFor(instrument))
}
