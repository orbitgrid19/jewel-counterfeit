package com.tulmade7.gifwop.presentation.app

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.domain.model.CaseOutcome
import com.tulmade7.gifwop.domain.model.Clue
import com.tulmade7.gifwop.domain.model.Instrument
import com.tulmade7.gifwop.domain.model.MaterialId
import com.tulmade7.gifwop.domain.model.Rank
import com.tulmade7.gifwop.domain.model.Verdict

fun spriteFor(slot: Int): Int = when (slot) {
    1 -> R.drawable.sprite_1
    2 -> R.drawable.sprite_2
    3 -> R.drawable.sprite_3
    4 -> R.drawable.sprite_4
    else -> R.drawable.sprite_5
}

@Composable
fun materialLabel(id: MaterialId): String = stringResource(
    when (id) {
        MaterialId.DIAMOND -> R.string.mat_diamond
        MaterialId.MOISSANITE -> R.string.mat_moissanite
        MaterialId.CUBIC_ZIRCONIA -> R.string.mat_cubic_zirconia
        MaterialId.AMETHYST -> R.string.mat_amethyst
        MaterialId.RUBY -> R.string.mat_ruby
        MaterialId.RED_SPINEL -> R.string.mat_red_spinel
        MaterialId.ALMANDINE_GARNET -> R.string.mat_almandine_garnet
        MaterialId.EMERALD -> R.string.mat_emerald
        MaterialId.PERIDOT -> R.string.mat_peridot
        MaterialId.GREEN_PASTE_GLASS -> R.string.mat_green_paste_glass
        MaterialId.SAPPHIRE -> R.string.mat_sapphire
        MaterialId.BLUE_TOPAZ -> R.string.mat_blue_topaz
        MaterialId.NATURAL_PEARL -> R.string.mat_natural_pearl
        MaterialId.IMITATION_PEARL -> R.string.mat_imitation_pearl
    }
)

@Composable
fun instrumentLabel(instrument: Instrument): String = stringResource(
    when (instrument) {
        Instrument.WEIGH -> R.string.inst_weigh
        Instrument.SCRATCH -> R.string.inst_scratch
        Instrument.POLARIZE -> R.string.inst_polarize
    }
)

@Composable
fun instrumentMark(instrument: Instrument): String = stringResource(
    when (instrument) {
        Instrument.WEIGH -> R.string.mark_weigh
        Instrument.SCRATCH -> R.string.mark_scratch
        Instrument.POLARIZE -> R.string.mark_polarize
    }
)

@Composable
fun instrumentMeasures(instrument: Instrument): String = stringResource(
    when (instrument) {
        Instrument.WEIGH -> R.string.measures_weigh
        Instrument.SCRATCH -> R.string.measures_scratch
        Instrument.POLARIZE -> R.string.measures_polarize
    }
)

@Composable
fun bandLabel(instrument: Instrument, band: Int): String = stringResource(
    when (instrument) {
        Instrument.WEIGH -> when (band) {
            0 -> R.string.band_w_light
            1 -> R.string.band_w_medium
            2 -> R.string.band_w_medium_heavy
            3 -> R.string.band_w_heavy
            else -> R.string.band_w_very_heavy
        }
        Instrument.SCRATCH -> when (band) {
            0 -> R.string.band_s_soft
            1 -> R.string.band_s_firm
            2 -> R.string.band_s_hard
            else -> R.string.band_s_supreme
        }
        Instrument.POLARIZE -> when (band) {
            0 -> R.string.band_p_singly
            1 -> R.string.band_p_doubly
            else -> R.string.band_p_aggregate
        }
    }
)

@Composable
fun clueLabel(clue: Clue): String = stringResource(
    when (clue) {
        Clue.SWIRLED_BUBBLES -> R.string.clue_swirled_bubbles
        Clue.RAZOR_FACETS -> R.string.clue_razor_facets
        Clue.SILK_INCLUSIONS -> R.string.clue_silk_inclusions
        Clue.JARDIN_FLECKS -> R.string.clue_jardin_flecks
        Clue.GLASSY_EVEN -> R.string.clue_glassy_even
        Clue.BASAL_CLEAVAGE -> R.string.clue_basal_cleavage
        Clue.EVEN_COLOUR -> R.string.clue_even_colour
        Clue.NATURAL_WEAR -> R.string.clue_natural_wear
    }
)

@Composable
fun rankLabel(rank: Rank): String = stringResource(
    when (rank) {
        Rank.APPRENTICE -> R.string.rank_apprentice
        Rank.APPRAISER -> R.string.rank_appraiser
        Rank.COURT_ASSAYER -> R.string.rank_court_assayer
    }
)

@Composable
fun verdictLabel(verdict: Verdict?): String = stringResource(
    when (verdict) {
        Verdict.GENUINE -> R.string.verdict_genuine
        Verdict.FAKE -> R.string.verdict_fake
        null -> R.string.verdict_none
    }
)

@Composable
fun outcomeHeadline(outcome: CaseOutcome): String = stringResource(
    when (outcome) {
        CaseOutcome.SEALED -> R.string.outcome_sealed
        CaseOutcome.FILED -> R.string.outcome_filed
        CaseOutcome.REVOKED -> R.string.outcome_revoked
    }
)

@Composable
fun outcomeLine(outcome: CaseOutcome): String = stringResource(
    when (outcome) {
        CaseOutcome.SEALED -> R.string.outcome_line_sealed
        CaseOutcome.FILED -> R.string.outcome_line_filed
        CaseOutcome.REVOKED -> R.string.outcome_line_revoked
    }
)
