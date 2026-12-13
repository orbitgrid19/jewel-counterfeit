package com.tulmade7.gifwop.presentation.menu

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.SurfaceBench

@Composable
fun RankBadge(label: String, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(10.dp)
    Surface(
        modifier = modifier
            .height(34.dp)
            .border(2.dp, BrassGold.copy(alpha = 0.55f), shape),
        shape = shape,
        color = SurfaceBench.copy(alpha = 0.88f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = stringResource(R.string.mark_rank),
                style = MaterialTheme.typography.labelSmall,
                color = BrassGold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = Champagne,
                maxLines = 1
            )
        }
    }
}
