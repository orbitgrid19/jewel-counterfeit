package com.tulmade7.gifwop.presentation.catalog

import com.tulmade7.gifwop.domain.usecase.CatalogVerdictRow

data class CatalogUiState(
    val rulesTab: Boolean = false,
    val filtered: Boolean = false,
    val rows: List<CatalogVerdictRow> = emptyList()
) {
    val consistentCount: Int get() = rows.count { it.consistent }
}
