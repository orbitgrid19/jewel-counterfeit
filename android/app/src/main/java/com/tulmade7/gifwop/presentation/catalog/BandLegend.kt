package com.tulmade7.gifwop.presentation.catalog

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.presentation.app.instrumentLabel
import com.tulmade7.gifwop.presentation.app.instrumentMark
import com.tulmade7.gifwop.presentation.app.instrumentMeasures

@Composable
fun BandLegend(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Instrument.entries.forEach { instrument ->
            BenchPanel(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row {
                        Text(
                            text = instrumentMark(instrument),
                            style = MaterialTheme.typography.titleMedium,
                            color = BrassGold,
                            modifier = Modifier.width(38.dp)
                        )
                        Text(
                            text = instrumentLabel(instrument),
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = instrumentMeasures(instrument),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = thresholdLine(instrument),
                        style = MaterialTheme.typography.labelSmall,
                        color = Champagne
                    )
                }
            }
        }
        BenchPanel(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = stringResource(R.string.rules_title),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
                Text(
                    text = stringResource(R.string.rule_one),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimary
                )
                Text(
                    text = stringResource(R.string.rule_two),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimary
                )
                Text(
                    text = stringResource(R.string.rule_three),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimary
                )
                Text(
                    text = stringResource(R.string.rule_four),
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextPrimary
                )
            }
        }
    }
}

@Composable
private fun thresholdLine(instrument: Instrument): String = stringResource(
    when (instrument) {
        Instrument.WEIGH -> R.string.thresholds_weigh
        Instrument.SCRATCH -> R.string.thresholds_scratch
        Instrument.POLARIZE -> R.string.thresholds_polarize
    }
)
