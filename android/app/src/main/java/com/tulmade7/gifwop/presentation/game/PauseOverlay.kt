package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.core.ui.PrimaryButton
import com.tulmade7.gifwop.core.ui.SecondaryButton

@Composable
fun PauseOverlay(
    filed: Int,
    chargesLeft: Int,
    sealsLeft: Int,
    onResume: () -> Unit,
    onMenu: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BenchBlack.copy(alpha = 0.90f)),
        contentAlignment = Alignment.Center
    ) {
        BenchPanel(
            modifier = Modifier
                .safeDrawingPadding()
                .padding(horizontal = 28.dp)
                .width(312.dp),
            elevation = 22.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.pause_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Champagne
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = stringResource(R.string.pause_filed, filed),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.pause_charges, chargesLeft),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.pause_seals, sealsLeft),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(20.dp))
                PrimaryButton(
                    text = stringResource(R.string.cta_resume),
                    onClick = onResume,
                    height = 56.dp,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                SecondaryButton(
                    text = stringResource(R.string.cta_menu),
                    onClick = onMenu,
                    iconRes = R.drawable.icon_home,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
