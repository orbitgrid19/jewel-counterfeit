package com.tulmade7.gifwop.domain.repository

import com.tulmade7.gifwop.domain.model.PlayerStats

interface StatsRepository {
    fun load(): PlayerStats
    fun save(stats: PlayerStats)
}
