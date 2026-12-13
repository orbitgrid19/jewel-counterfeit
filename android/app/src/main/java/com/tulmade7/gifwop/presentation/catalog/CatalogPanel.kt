package com.tulmade7.gifwop.presentation.catalog

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.SurfaceBench
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.ui.BandPill
import com.tulmade7.gifwop.core.ui.BenchBackground
import com.tulmade7.gifwop.core.ui.GlyphButton
import com.tulmade7.gifwop.core.ui.SecondaryButton
import com.tulmade7.gifwop.domain.model.Reading

@Composable
fun CatalogPanel(
    rulesTab: Boolean,
    fromBench: Boolean,
    readings: List<Reading>,
    onBack: () -> Unit
) {
    val viewModel: CatalogViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(readings, rulesTab, fromBench) {
        viewModel.load(rulesTab, fromBench, readings)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BenchBackground(
            overlay = listOf(
                BenchBlack.copy(alpha = 0.97f),
                SurfaceBench.copy(alpha = 0.93f),
                BenchBlack.copy(alpha = 0.97f)
            )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(SurfaceBench.copy(alpha = 0.86f))
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                GlyphButton(
                    drawableId = R.drawable.icon_home,
                    label = stringResource(R.string.cd_home),
                    onClick = onBack
                )
                Text(
                    text = stringResource(R.string.catalog_title),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextPrimary,
                    textAlign = TextAlign.Center,
                    maxLines = 1
                )
                BandPill(
                    text = stringResource(
                        if (state.filtered) R.string.catalog_filter_consistent
                        else R.string.catalog_filter_all
                    ),
                    tint = Champagne
                )
            }
            TabRow(
                selectedTabIndex = if (state.rulesTab) 1 else 0,
                containerColor = SurfaceBench.copy(alpha = 0.6f),
                contentColor = BrassGold
            ) {
                Tab(
                    selected = !state.rulesTab,
                    onClick = { viewModel.selectTab(false) },
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(
                        text = stringResource(R.string.tab_materials),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (state.rulesTab) TextMuted else Champagne
                    )
                }
                Tab(
                    selected = state.rulesTab,
                    onClick = { viewModel.selectTab(true) },
                    modifier = Modifier.height(48.dp)
                ) {
                    Text(
                        text = stringResource(R.string.tab_rules),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (state.rulesTab) Champagne else TextMuted
                    )
                }
            }
            Box(modifier = Modifier.weight(1f)) {
                if (state.rulesTab) {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        item { BandLegend() }
                    }
                } else if (state.rows.isEmpty() || state.consistentCount == 0) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(28.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.catalog_empty),
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextMuted,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.rows) { row ->
                            MaterialRow(row = row, highlight = state.filtered)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.cta_back),
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
            )
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}
