package com.tulmade7.gifwop.data.repository

import com.tulmade7.gifwop.data.local.StatsPreferences
import com.tulmade7.gifwop.domain.model.PlayerStats
import com.tulmade7.gifwop.domain.repository.StatsRepository

class StatsRepositoryImpl(private val store: StatsPreferences) : StatsRepository {

    override fun load(): PlayerStats = store.read()

    override fun save(stats: PlayerStats) = store.write(stats)
}
