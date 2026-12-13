package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.SurfaceRaised
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.ui.BandPill
import com.tulmade7.gifwop.domain.model.Reading
import com.tulmade7.gifwop.presentation.app.bandLabel
import com.tulmade7.gifwop.presentation.app.instrumentLabel
import com.tulmade7.gifwop.presentation.app.instrumentMark

@Composable
fun ReadingRow(
    reading: Reading,
    locked: Boolean,
    onCite: () -> Unit,
    modifier: Modifier = Modifier
) {
    val citedLabel = stringResource(
        if (reading.cited) R.string.cd_cited else R.string.cd_not_cited
    )
    Surface(
        onClick = onCite,
        enabled = !locked,
        modifier = modifier
            .fillMaxWidth()
            .height(40.dp)
            .semantics {
                stateDescription = citedLabel
                liveRegion = LiveRegionMode.Polite
            },
        shape = RoundedCornerShape(8.dp),
        color = if (reading.cited) SurfaceRaised else BenchBlack.copy(alpha = 0.35f),
        border = BorderStroke(1.dp, if (reading.cited) BrassGold else Hairline)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = instrumentMark(reading.instrument),
                style = MaterialTheme.typography.labelSmall,
                color = BrassGold,
                modifier = Modifier.width(26.dp)
            )
            Text(
                text = instrumentLabel(reading.instrument),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                modifier = Modifier.width(66.dp),
                maxLines = 1
            )
            BandPill(
                text = bandLabel(reading.instrument, reading.band),
                tint = Champagne,
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .background(
                        if (reading.cited) BrassGold else BenchBlack.copy(alpha = 0.6f),
                        RoundedCornerShape(6.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(
                        if (reading.cited) R.string.mark_intact else R.string.mark_cite
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (reading.cited) BenchBlack else TextMuted
                )
            }
        }
    }
}
