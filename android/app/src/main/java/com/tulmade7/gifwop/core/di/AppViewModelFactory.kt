package com.tulmade7.gifwop.core.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.tulmade7.gifwop.data.sample.SampleData
import com.tulmade7.gifwop.domain.repository.StatsRepository
import com.tulmade7.gifwop.domain.usecase.EvaluateVerdictUseCase
import com.tulmade7.gifwop.domain.usecase.GenerateCaseUseCase
import com.tulmade7.gifwop.domain.usecase.ResolveRankUseCase
import com.tulmade7.gifwop.domain.usecase.RunInstrumentUseCase
import com.tulmade7.gifwop.domain.usecase.ScoreCaseUseCase
import com.tulmade7.gifwop.domain.usecase.ShortlistMaterialsUseCase
import com.tulmade7.gifwop.presentation.app.AppViewModel
import com.tulmade7.gifwop.presentation.catalog.CatalogViewModel
import com.tulmade7.gifwop.presentation.game.GameViewModel
import com.tulmade7.gifwop.presentation.gameover.GameOverViewModel
import com.tulmade7.gifwop.presentation.menu.MenuViewModel
import com.tulmade7.gifwop.presentation.splash.SplashViewModel

class AppViewModelFactory(
    private val stats: StatsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val created: ViewModel = when {
            modelClass.isAssignableFrom(AppViewModel::class.java) -> AppViewModel()
            modelClass.isAssignableFrom(SplashViewModel::class.java) -> SplashViewModel()
            modelClass.isAssignableFrom(MenuViewModel::class.java) ->
                MenuViewModel(stats, ResolveRankUseCase())
            modelClass.isAssignableFrom(GameViewModel::class.java) -> GameViewModel(
                stats = stats,
                generateCase = GenerateCaseUseCase(
                    catalog = SampleData.CATALOG,
                    substitutions = SampleData.SUBSTITUTIONS,
                    clues = SampleData.CLUES,
                    fallback = SampleData.FALLBACK_SAMPLES
                ),
                runInstrument = RunInstrumentUseCase(SampleData.CATALOG),
                evaluateVerdict = EvaluateVerdictUseCase(SampleData.CATALOG),
                shortlist = ShortlistMaterialsUseCase(SampleData.CATALOG),
                scoreCase = ScoreCaseUseCase(),
                resolveRank = ResolveRankUseCase()
            )
            modelClass.isAssignableFrom(GameOverViewModel::class.java) ->
                GameOverViewModel(stats, ResolveRankUseCase())
            modelClass.isAssignableFrom(CatalogViewModel::class.java) ->
                CatalogViewModel(ShortlistMaterialsUseCase(SampleData.CATALOG))
            else -> throw IllegalArgumentException(modelClass.name)
        }
        return created as T
    }
}
