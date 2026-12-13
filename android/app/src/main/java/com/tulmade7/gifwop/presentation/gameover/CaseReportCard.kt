package com.tulmade7.gifwop.presentation.gameover

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Hairline
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.domain.model.CaseResult

@Composable
fun CaseReportCard(result: CaseResult, modifier: Modifier = Modifier) {
    BenchPanel(modifier = modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            Text(
                text = stringResource(R.string.report_title),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            Spacer(modifier = Modifier.height(6.dp))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                result.rows.forEach { row ->
                    VerdictBreakdownRow(row = row)
                    Spacer(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(Hairline.copy(alpha = 0.5f))
                    )
                }
            }
            if (result.newRecord) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(BrassGold, RoundedCornerShape(8.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.report_new_record),
                        style = MaterialTheme.typography.labelSmall,
                        color = BenchBlack
                    )
                }
            }
        }
    }
}
