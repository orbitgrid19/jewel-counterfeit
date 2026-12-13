package com.tulmade7.gifwop.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val CasinoGoldScheme = darkColorScheme(
    primary = BrassGold,
    onPrimary = BenchBlack,
    primaryContainer = VelvetWarm,
    onPrimaryContainer = Champagne,
    secondary = Champagne,
    onSecondary = BenchBlack,
    secondaryContainer = SurfaceRaised,
    onSecondaryContainer = Champagne,
    tertiary = GenuineGreen,
    onTertiary = BenchBlack,
    background = BenchBlack,
    onBackground = TextPrimary,
    surface = SurfaceBench,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceRaised,
    onSurfaceVariant = TextSecondary,
    outline = Hairline,
    outlineVariant = TextMuted,
    error = FakeRed,
    onError = TextPrimary
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CasinoGoldScheme,
        typography = AppTypography,
        content = content
    )
}
