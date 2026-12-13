package com.tulmade7.gifwop.presentation.catalog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.SurfaceRaised
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.ui.BandPill
import com.tulmade7.gifwop.core.ui.formatGravity
import com.tulmade7.gifwop.core.ui.formatHardness
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.usecase.CatalogVerdictRow
import com.tulmade7.gifwop.presentation.app.bandLabel
import com.tulmade7.gifwop.presentation.app.instrumentLabel
import com.tulmade7.gifwop.presentation.app.materialLabel
import com.tulmade7.gifwop.presentation.app.spriteFor

@Composable
fun MaterialRow(row: CatalogVerdictRow, highlight: Boolean, modifier: Modifier = Modifier) {
    val material = row.material
    val name = materialLabel(material.id)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .alpha(if (row.consistent) 1f else 0.42f),
        shape = RoundedCornerShape(12.dp),
        color = SurfaceRaised.copy(alpha = 0.88f),
        border = BorderStroke(
            if (row.consistent && highlight) 2.dp else 1.dp,
            if (row.consistent && highlight) BrassGold else Hairline
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Image(
                    painter = painterResource(spriteFor(material.slot)),
                    contentDescription = name,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(40.dp)
                )
                if (!row.consistent) {
                    Box(
                        modifier = Modifier
                            .size(width = 40.dp, height = 2.dp)
                            .background(FakeRed)
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1
                )
                Text(
                    text = stringResource(
                        R.string.catalog_numbers,
                        formatGravity(material.specificGravity),
                        formatHardness(material.hardness)
                    ),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    maxLines = 1
                )
                if (!row.consistent && row.ruledOutBy != null) {
                    Text(
                        text = stringResource(
                            R.string.catalog_ruled_out,
                            instrumentLabel(row.ruledOutBy)
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = FakeRed,
                        maxLines = 1
                    )
                }
            }
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                BandPill(
                    text = bandLabel(Instrument.WEIGH, material.weight.ordinal),
                    tint = Champagne
                )
                BandPill(
                    text = bandLabel(Instrument.SCRATCH, material.scratch.ordinal),
                    tint = Champagne
                )
                BandPill(
                    text = bandLabel(Instrument.POLARIZE, material.optic.ordinal),
                    tint = Champagne
                )
            }
        }
    }
}
