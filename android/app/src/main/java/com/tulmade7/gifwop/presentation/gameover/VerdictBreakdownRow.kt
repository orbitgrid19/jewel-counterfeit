package com.tulmade7.gifwop.presentation.gameover

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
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
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.domain.model.VerdictRow
import com.tulmade7.gifwop.presentation.app.materialLabel
import com.tulmade7.gifwop.presentation.app.spriteFor
import com.tulmade7.gifwop.presentation.app.verdictLabel

@Composable
fun VerdictBreakdownRow(row: VerdictRow, modifier: Modifier = Modifier) {
    val truth = materialLabel(row.actual)
    val claimed = materialLabel(row.claimed)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Image(
            painter = painterResource(spriteFor(row.slot)),
            contentDescription = claimed,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(32.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = stringResource(R.string.report_claim, claimed),
                style = MaterialTheme.typography.labelSmall,
                color = TextPrimary,
                maxLines = 1
            )
            Text(
                text = stringResource(R.string.report_truth, truth),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                maxLines = 1
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = verdictLabel(row.verdict),
                style = MaterialTheme.typography.labelSmall,
                color = if (row.correct) GenuineGreen else FakeRed,
                maxLines = 1
            )
            Text(
                text = stringResource(
                    if (row.evidenced) R.string.report_evidenced else R.string.report_instinct
                ),
                style = MaterialTheme.typography.labelSmall,
                color = Champagne.copy(alpha = 0.72f),
                maxLines = 1
            )
        }
        Text(
            text = stringResource(if (row.correct) R.string.mark_intact else R.string.mark_spent),
            style = MaterialTheme.typography.titleMedium,
            color = if (row.correct) GenuineGreen else FakeRed
        )
    }
}
