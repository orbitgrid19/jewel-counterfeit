package com.tulmade7.gifwop.presentation.game

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.tulmade7.gifwop.R
import com.tulmade7.gifwop.core.theme.FakeLabel
import com.tulmade7.gifwop.core.theme.FakeRed
import com.tulmade7.gifwop.core.theme.GenuineGreen
import com.tulmade7.gifwop.domain.model.Verdict

@Composable
fun VerdictBar(
    enabled: Boolean,
    onVerdict: (Verdict) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        VerdictButton(
            text = stringResource(R.string.verdict_genuine),
            mark = stringResource(R.string.mark_intact),
            accent = GenuineGreen,
            fill = Color(0xFF1A2A20),
            enabled = enabled,
            onClick = { onVerdict(Verdict.GENUINE) },
            modifier = Modifier.weight(1f)
        )
        VerdictButton(
            text = stringResource(R.string.verdict_fake),
            mark = stringResource(R.string.mark_spent),
            accent = FakeLabel,
            fill = Color(0xFF2A1612),
            enabled = enabled,
            onClick = { onVerdict(Verdict.FAKE) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun VerdictButton(
    text: String,
    mark: String,
    accent: Color,
    fill: Color,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(13.dp),
        border = BorderStroke(2.dp, if (enabled) accent else FakeRed.copy(alpha = 0.12f)),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = fill,
            contentColor = accent,
            disabledContainerColor = fill.copy(alpha = 0.4f),
            disabledContentColor = accent.copy(alpha = 0.38f)
        ),
        modifier = modifier.heightIn(min = 52.dp)
    ) {
        Text(
            text = mark,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1
        )
    }
}
