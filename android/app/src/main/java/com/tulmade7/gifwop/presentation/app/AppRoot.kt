package com.tulmade7.gifwop.presentation.app

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tulmade7.gifwop.core.di.ServiceLocator
import com.tulmade7.gifwop.core.navigation.Screen
import com.tulmade7.gifwop.core.theme.BenchBlack
import com.tulmade7.gifwop.presentation.catalog.CatalogPanel
import com.tulmade7.gifwop.presentation.game.GameScreen
import com.tulmade7.gifwop.presentation.gameover.GameOverScreen
import com.tulmade7.gifwop.presentation.menu.MenuScreen
import com.tulmade7.gifwop.presentation.splash.SplashScreen

@Composable
fun AppRoot() {
    val appViewModel: AppViewModel = viewModel(factory = ServiceLocator.viewModelFactory())
    val screen by appViewModel.screen.collectAsStateWithLifecycle()
    val activity = LocalContext.current as? Activity

    BackHandler(enabled = screen !is Screen.Splash) {
        if (!appViewModel.back()) activity?.finish()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BenchBlack)
    ) {
        AnimatedContent(
            targetState = screen,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = {
                val enter = fadeIn(animationSpec = tween(320, easing = FastOutSlowInEasing)) +
                    slideInVertically(
                        animationSpec = tween(320, easing = FastOutSlowInEasing),
                        initialOffsetY = { height -> height / 16 }
                    )
                enter togetherWith fadeOut(animationSpec = tween(240))
            },
            label = "appRoot"
        ) { target ->
            when (target) {
                is Screen.Splash -> SplashScreen(
                    onFinished = { appViewModel.openMenu() }
                )

                is Screen.Menu -> MenuScreen(
                    onPlay = { appViewModel.openCase() },
                    onCatalog = { appViewModel.openCatalog(false, false, emptyList()) },
                    onRules = { appViewModel.openCatalog(true, false, emptyList()) }
                )

                is Screen.Game -> GameScreen(
                    caseIndex = target.caseIndex,
                    attempt = target.attempt,
                    onCaseClosed = { result -> appViewModel.showResult(result) },
                    onShortlist = { readings ->
                        appViewModel.openCatalog(false, true, readings)
                    },
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.GameOver -> GameOverScreen(
                    result = target.result,
                    onPlayAgain = { appViewModel.openCase() },
                    onMenu = { appViewModel.openMenu() }
                )

                is Screen.Catalog -> CatalogPanel(
                    rulesTab = target.rulesTab,
                    fromBench = target.fromBench,
                    readings = target.readings,
                    onBack = { if (!appViewModel.back()) appViewModel.openMenu() }
                )
            }
        }
    }
}
