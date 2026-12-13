package com.tulmade7.gifwop.presentation.menu

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextPrimary
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.ui.BenchBackground
import com.tulmade7.gifwop.core.ui.BenchPanel
import com.tulmade7.gifwop.core.ui.PrimaryButton
import com.tulmade7.gifwop.core.ui.SecondaryButton
import com.tulmade7.gifwop.core.ui.StatCard
import com.tulmade7.gifwop.core.ui.formatPercent
import com.tulmade7.gifwop.core.ui.formatPoints
import com.tulmade7.gifwop.presentation.app.rankLabel

@Composable
fun MenuScreen(
    onPlay: () -> Unit,
    onCatalog: () -> Unit,
    onRules: () -> Unit
) {
    val viewModel: MenuViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    var raised by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.refresh()
        raised = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BenchBackground(
            overlay = listOf(
                BenchBlack.copy(alpha = 0.20f),
                BenchBlack.copy(alpha = 0.05f),
                BenchBlack.copy(alpha = 0.80f),
                BenchBlack
            )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 24.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = stringResource(R.string.cd_logo),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(96.dp)
                        .border(2.dp, BrassGold.copy(alpha = 0.32f), CircleShape)
                        .padding(8.dp)
                )
                RankBadge(label = rankLabel(state.rank))
            }
            Spacer(modifier = Modifier.weight(1f))
            AnimatedVisibility(
                visible = raised,
                enter = fadeIn(animationSpec = tween(420, easing = FastOutSlowInEasing)) +
                    slideInVertically(
                        animationSpec = tween(420, easing = FastOutSlowInEasing),
                        initialOffsetY = { it / 4 }
                    )
            ) {
                MenuSheet(
                    state = state,
                    onPlay = onPlay,
                    onCatalog = onCatalog,
                    onRules = onRules
                )
            }
        }
    }
}

@Composable
private fun MenuSheet(
    state: MenuUiState,
    onPlay: () -> Unit,
    onCatalog: () -> Unit,
    onRules: () -> Unit
) {
    BenchPanel(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp),
        elevation = 18.dp,
        borderAlpha = 0.28f
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 18.dp)
        ) {
            Text(
                text = stringResource(R.string.brand_title),
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.menu_tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )
            Spacer(modifier = Modifier.height(16.dp))
            MenuStats(state = state)
            Spacer(modifier = Modifier.height(16.dp))
            PrimaryButton(
                text = stringResource(R.string.cta_play),
                onClick = onPlay,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SecondaryButton(
                    text = stringResource(R.string.cta_catalog),
                    onClick = onCatalog,
                    modifier = Modifier.weight(1f)
                )
                SecondaryButton(
                    text = stringResource(R.string.cta_rules),
                    onClick = onRules,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun MenuStats(state: MenuUiState) {
    val showBest = state.bestScore > 0
    val showCases = state.casesCleared > 0
    val showAccuracy = state.hasRecord && state.accuracy > 0
    val visible = listOf(showBest, showCases, showAccuracy).count { it }
    if (visible < 2) {
        Text(
            text = stringResource(R.string.menu_no_record),
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted
        )
        return
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (showBest) {
            StatCard(
                label = stringResource(R.string.stat_best_score),
                value = formatPoints(state.bestScore),
                accent = Champagne,
                modifier = Modifier.weight(1f)
            )
        }
        if (showCases) {
            StatCard(
                label = stringResource(R.string.stat_cases_solved),
                value = state.casesCleared.toString(),
                accent = BrassGold,
                modifier = Modifier.weight(1f)
            )
        }
        if (showAccuracy) {
            StatCard(
                label = stringResource(R.string.stat_accuracy),
                value = formatPercent(state.accuracy),
                accent = GenuineGreen,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
