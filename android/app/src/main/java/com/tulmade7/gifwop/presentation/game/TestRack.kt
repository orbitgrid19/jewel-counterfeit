package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.SurfaceRaised
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.VelvetWarm
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.presentation.app.instrumentLabel
import com.tulmade7.gifwop.presentation.app.instrumentMark

@Composable
fun TestRack(
    selected: Instrument?,
    enabledFor: (Instrument) -> Boolean,
    onSelect: (Instrument) -> Unit,
    modifier: Modifier = Modifier
) {
    val usedLabel = stringResource(R.string.cd_instrument_used)
    val readyLabel = stringResource(R.string.cd_instrument_ready)
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Instrument.entries.forEach { instrument ->
            val usable = enabledFor(instrument)
            val active = selected == instrument
            Surface(
                onClick = { onSelect(instrument) },
                enabled = usable,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp)
                    .semantics { stateDescription = if (usable) readyLabel else usedLabel },
                shape = RoundedCornerShape(12.dp),
                color = if (active) VelvetWarm else SurfaceRaised.copy(alpha = if (usable) 1f else 0.38f),
                border = BorderStroke(
                    if (active) 2.dp else 1.dp,
                    when {
                        active -> BrassGold
                        usable -> Hairline
                        else -> Hairline.copy(alpha = 0.4f)
                    }
                )
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = instrumentMark(instrument),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (active) BrassGold else TextMuted
                    )
                    Text(
                        text = instrumentLabel(instrument),
                        style = MaterialTheme.typography.labelSmall,
                        color = when {
                            active -> Champagne
                            usable -> Champagne.copy(alpha = 0.8f)
                            else -> TextMuted.copy(alpha = 0.55f)
                        },
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                }
            }
        }
    }
}
