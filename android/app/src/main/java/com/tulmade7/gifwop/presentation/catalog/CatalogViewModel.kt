package com.tulmade7.gifwop.presentation.catalog

import androidx.lifecycle.ViewModel
import com.tulmade7.gifwop.domain.model.Reading
import com.tulmade7.gifwop.domain.usecase.ShortlistMaterialsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CatalogViewModel(
    private val shortlist: ShortlistMaterialsUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CatalogUiState())
    val state: StateFlow<CatalogUiState> = _state.asStateFlow()

    fun load(rulesTab: Boolean, fromBench: Boolean, readings: List<Reading>) {
        _state.value = CatalogUiState(
            rulesTab = rulesTab,
            filtered = fromBench && readings.isNotEmpty(),
            rows = shortlist.rows(readings)
        )
    }

    fun selectTab(rulesTab: Boolean) {
        _state.update { it.copy(rulesTab = rulesTab) }
    }
}
