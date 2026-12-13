package com.tulmade7.gifwop.presentation.game

import com.tulmade7.gifwop.core.config.GameConfig
import com.tulmade7.gifwop.domain.model.GemSample
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.Rank
import com.tulmade7.gifwop.domain.model.Reading

enum class VerdictFeedback { CORRECT, WRONG }

data class GameUiState(
    val ready: Boolean = false,
    val caseIndex: Int = 0,
    val rank: Rank = Rank.APPRENTICE,
    val samples: List<GemSample> = emptyList(),
    val selected: Int = 0,
    val instrument: Instrument? = null,
    val chargesLeft: Int = 0,
    val sealsLeft: Int = GameConfig.CREDIBILITY_SEALS,
    val score: Int = 0,
    val streak: Int = 0,
    val multiplier: Float = 1f,
    val testing: Boolean = false,
    val shortlistCount: Int = 0,
    val paused: Boolean = false,
    val feedback: VerdictFeedback? = null,
    val closed: Boolean = false
) {
    val current: GemSample? get() = samples.getOrNull(selected)
    val filed: Int get() = samples.count { it.resolved }
    val currentReadings: List<Reading> get() = current?.readings.orEmpty()
}
