package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.FakeRed

@Composable
fun CredibilityStrip(sealsLeft: Int, modifier: Modifier = Modifier) {
    val description = stringResource(R.string.cd_seals, sealsLeft, GameConfig.CREDIBILITY_SEALS)
    val intactMark = stringResource(R.string.mark_intact)
    val spentMark = stringResource(R.string.mark_spent)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .semantics { stateDescription = description },
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        repeat(GameConfig.CREDIBILITY_SEALS) { index ->
            val intact = index < sealsLeft
            Box(
                modifier = Modifier
                    .size(18.dp)
                    .background(
                        if (intact) BrassGold else BenchBlack.copy(alpha = 0.6f),
                        CircleShape
                    )
                    .border(
                        1.5.dp,
                        if (intact) BrassGold else FakeRed.copy(alpha = 0.7f),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (intact) intactMark else spentMark,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (intact) BenchBlack else FakeRed.copy(alpha = 0.75f)
                )
            }
            if (index < GameConfig.CREDIBILITY_SEALS - 1) {
                Box(modifier = Modifier.size(8.dp))
            }
        }
    }
}
