package com.tulmade7.gifwop.presentation.splash

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.core.theme.BrassGold
import com.tulmade7.gifwop.core.theme.Champagne
import com.tulmade7.gifwop.core.theme.SurfaceRaised
import com.tulmade7.gifwop.core.theme.TextMuted
import com.tulmade7.gifwop.core.theme.TextSecondary
import com.tulmade7.gifwop.core.ui.BenchBackground
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val viewModel: SplashViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val finished by viewModel.finished.collectAsStateWithLifecycle()
    var revealed by remember { mutableStateOf(false) }
    var handedOver by remember { mutableStateOf(false) }

    LaunchedEffect(finished) {
        if (finished && !handedOver) {
            handedOver = true
            onFinished()
        }
    }
    LaunchedEffect(Unit) {
        revealed = true
    }

    val transition = rememberInfiniteTransition(label = "assay")
    val sparkle by transition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.75f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sparkle"
    )
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 5200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "drift"
    )
    val sweep by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "sweep"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        BenchBackground(
            overlay = listOf(
                BenchBlack.copy(alpha = 0.90f),
                BenchBlack.copy(alpha = 0.95f),
                BenchBlack
            )
        )
        Canvas(modifier = Modifier.fillMaxSize()) {
            repeat(14) { index ->
                val fx = ((index * 37) % 100) / 100f
                val fy = (drift + index / 14f) % 1f
                drawCircle(
                    color = Champagne.copy(alpha = 0.05f + 0.10f * (1f - fy)),
                    radius = size.minDimension * (0.0035f + 0.0025f * fx),
                    center = Offset(size.width * fx, size.height * (0.08f + 0.78f * fy))
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(0.32f))
            AnimatedVisibility(
                visible = revealed,
                enter = fadeIn(animationSpec = tween(520)) + scaleIn(
                    animationSpec = spring(dampingRatio = 0.55f, stiffness = 700f),
                    initialScale = 0.82f
                )
            ) {
                Box(
                    modifier = Modifier.size(196.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val radius = size.minDimension / 2f
                        val center = Offset(size.width / 2f, size.height / 2f)
                        drawCircle(
                            color = BrassGold.copy(alpha = 0.16f),
                            radius = radius * 0.98f,
                            center = center
                        )
                        drawCircle(
                            color = BrassGold.copy(alpha = 0.35f),
                            radius = radius * 0.86f,
                            center = center,
                            style = Stroke(width = 2.dp.toPx())
                        )
                        repeat(4) { index ->
                            val angle = (index * 90f + 45f) * 0.01745329f
                            drawCircle(
                                color = Champagne.copy(alpha = sparkle),
                                radius = radius * 0.045f,
                                center = Offset(
                                    center.x + radius * 0.82f * cos(angle),
                                    center.y + radius * 0.82f * sin(angle)
                                )
                            )
                        }
                        val band = size.width * (sweep * 1.6f - 0.3f)
                        drawCircle(
                            color = Champagne.copy(alpha = 0.10f),
                            radius = size.minDimension * 0.07f,
                            center = Offset(band, center.y)
                        )
                    }
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.cd_logo),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(164.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = stringResource(R.string.brand_title),
                style = MaterialTheme.typography.displaySmall,
                color = Champagne,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = stringResource(R.string.brand_subtitle),
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(36.dp))
            LinearProgressIndicator(
                modifier = Modifier
                    .width(180.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp)),
                color = BrassGold,
                trackColor = SurfaceRaised
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.loader_caption),
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.weight(0.46f))
        }
    }
}
