package com.tulmade7.gifwop.core.di

import android.content.Context
import androidx.lifecycle.ViewModelProvider
import com.tulmade7.gifwop.data.local.StatsPreferences
import com.tulmade7.gifwop.data.repository.StatsRepositoryImpl
import com.tulmade7.gifwop.domain.repository.StatsRepository

object ServiceLocator {

    private var statsRepository: StatsRepository? = null
    private var factory: ViewModelProvider.Factory? = null

    fun init(context: Context) {
        if (statsRepository == null) {
            statsRepository = StatsRepositoryImpl(StatsPreferences(context))
        }
    }

    fun stats(): StatsRepository = requireNotNull(statsRepository) { NOT_READY }

    fun viewModelFactory(): ViewModelProvider.Factory {
        val existing = factory
        if (existing != null) return existing
        val created = AppViewModelFactory(stats())
        factory = created
        return created
    }

    private const val NOT_READY = "ServiceLocator.init must run before the first screen"
}
