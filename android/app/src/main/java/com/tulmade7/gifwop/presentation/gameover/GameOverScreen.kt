package com.tulmade7.gifwop.presentation.gameover

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.FakeLabel
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.theme.VelvetWarm
import com.tulmade7.gifwop.core.ui.BenchBackground
import com.tulmade7.gifwop.core.ui.PrimaryButton
import com.tulmade7.gifwop.core.ui.SecondaryButton
import com.tulmade7.gifwop.core.ui.StatCard
import com.tulmade7.gifwop.core.ui.formatPercent
import com.tulmade7.gifwop.core.ui.formatPoints
import com.tulmade7.gifwop.domain.model.CaseOutcome
import com.tulmade7.gifwop.domain.model.CaseResult
import com.tulmade7.gifwop.presentation.app.outcomeHeadline
import com.tulmade7.gifwop.presentation.app.outcomeLine

@Composable
fun GameOverScreen(
    result: CaseResult,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: GameOverViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    var settled by remember { mutableStateOf(false) }

    LaunchedEffect(result) {
        viewModel.refresh()
        settled = true
    }

    val headlineScale by animateFloatAsState(
        targetValue = if (settled) 1f else 0.9f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 700f),
        label = "headline"
    )
    val accent = when (result.outcome) {
        CaseOutcome.SEALED -> Champagne
        CaseOutcome.FILED -> BrassGold
        CaseOutcome.REVOKED -> FakeLabel
    }

    Box(modifier = Modifier.fillMaxSize()) {
        BenchBackground(
            overlay = listOf(
                BenchBlack.copy(alpha = 0.95f),
                VelvetWarm.copy(alpha = 0.85f),
                BenchBlack.copy(alpha = 0.95f)
            )
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = stringResource(R.string.cd_logo),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(72.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = outcomeHeadline(result.outcome),
                style = MaterialTheme.typography.headlineMedium,
                color = accent,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        scaleX = headlineScale
                        scaleY = headlineScale
                    }
                    .semantics { liveRegion = LiveRegionMode.Polite }
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = outcomeLine(result.outcome),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))
            CaseReportCard(result = result, modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(12.dp))
            ResultStats(result = result, best = state.bestScore)
            Spacer(modifier = Modifier.height(14.dp))
            PrimaryButton(
                text = stringResource(R.string.cta_play_again),
                onClick = onPlayAgain,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.cta_menu),
                onClick = onMenu,
                iconRes = R.drawable.icon_home,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))
        }
    }
}

@Composable
private fun ResultStats(result: CaseResult, best: Int) {
    val accuracy = if (result.total > 0) (result.correct * 100) / result.total else 0
    val showScore = result.score > 0
    val showAccuracy = accuracy > 0
    val showSaved = result.chargesSaved > 0
    val showBest = best > 0
    val visible = listOf(showScore, showAccuracy, showSaved).count { it }
    if (visible < 2) {
        if (showBest) {
            Text(
                text = stringResource(R.string.report_best, formatPoints(best)),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        } else {
            Text(
                text = stringResource(R.string.report_empty),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary
            )
        }
        return
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (showScore) {
            StatCard(
                label = stringResource(R.string.stat_score),
                value = formatPoints(result.score),
                accent = Champagne,
                modifier = Modifier.weight(1f)
            )
        }
        if (showAccuracy) {
            StatCard(
                label = stringResource(R.string.stat_accuracy),
                value = formatPercent(accuracy),
                accent = GenuineGreen,
                modifier = Modifier.weight(1f)
            )
        }
        if (showSaved) {
            StatCard(
                label = stringResource(R.string.stat_charges_saved),
                value = result.chargesSaved.toString(),
                accent = BrassGold,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
