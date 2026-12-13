package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.SurfaceRaised
import com.tulmade7.gifwop.core.theme.VelvetWarm
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.Verdict
import com.tulmade7.gifwop.presentation.app.spriteFor

@Composable
fun SampleStrip(
    samples: List<GemSample>,
    selected: Int,
    stateLabel: (GemSample) -> String,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        samples.forEachIndexed { index, sample ->
            val border = when {
                sample.verdict == Verdict.GENUINE -> GenuineGreen
                sample.verdict == Verdict.FAKE -> FakeRed
                index == selected -> BrassGold
                else -> Hairline
            }
            val description = stateLabel(sample)
            Surface(
                onClick = { onSelect(index) },
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .semantics { stateDescription = description },
                shape = RoundedCornerShape(12.dp),
                color = if (index == selected) VelvetWarm else SurfaceRaised,
                border = BorderStroke(if (index == selected) 2.dp else 1.dp, border),
                shadowElevation = if (index == selected) 8.dp else 2.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Image(
                        painter = painterResource(spriteFor(sample.slot)),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .padding(8.dp)
                            .fillMaxWidth()
                    )
                    if (sample.readings.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(3.dp)
                                .size(15.dp)
                                .background(BrassGold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = sample.readings.size.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = BenchBlack
                            )
                        }
                    }
                    if (sample.resolved) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(3.dp)
                                .size(10.dp)
                                .background(border, CircleShape)
                        )
                    }
                }
            }
        }
    }
}
