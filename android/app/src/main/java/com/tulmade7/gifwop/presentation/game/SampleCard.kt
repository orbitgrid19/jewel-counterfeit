package com.tulmade7.gifwop.presentation.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.theme.VelvetWarm
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.Verdict
import com.tulmade7.gifwop.presentation.app.clueLabel
import com.tulmade7.gifwop.presentation.app.materialLabel
import com.tulmade7.gifwop.presentation.app.spriteFor
import com.tulmade7.gifwop.presentation.app.verdictLabel

@Composable
fun SampleCard(
    sample: GemSample,
    onCite: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BenchPanel(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .background(VelvetWarm, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(spriteFor(sample.slot)),
                        contentDescription = materialLabel(sample.claimed),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(50.dp)
                    )
                }
                Spacer(modifier = Modifier.size(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.label_claimed),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                    Text(
                        text = materialLabel(sample.claimed),
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary,
                        maxLines = 2
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = clueLabel(sample.clue),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary,
                        maxLines = 2
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            if (sample.readings.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.empty_no_instrument),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                }
            } else {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    sample.readings.forEachIndexed { index, reading ->
                        AnimatedVisibility(
                            visible = true,
                            enter = slideInVertically(
                                animationSpec = tween(280),
                                initialOffsetY = { it / 2 }
                            ) + fadeIn(animationSpec = tween(280))
                        ) {
                            ReadingRow(
                                reading = reading,
                                locked = sample.resolved,
                                onCite = { onCite(index) }
                            )
                        }
                    }
                }
            }
            if (sample.resolved) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = verdictLabel(sample.verdict),
                    style = MaterialTheme.typography.labelSmall,
                    color = if (sample.verdict == Verdict.GENUINE) GenuineGreen else FakeRed
                )
            } else if (sample.readings.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = stringResource(R.string.hint_cite),
                    style = MaterialTheme.typography.labelSmall,
                    color = Champagne.copy(alpha = 0.7f)
                )
            }
            if (sample.resolved) {
                Spacer(modifier = Modifier.height(2.dp))
                Spacer(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(2.dp)
                        .background(BrassGold.copy(alpha = 0.25f))
                )
            }
        }
    }
}
