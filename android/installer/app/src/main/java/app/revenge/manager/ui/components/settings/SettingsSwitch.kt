package app.revenge.manager.ui.components.settings

import androidx.compose.foundation.clickable
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import app.revenge.manager.ui.theme.Discord

@Composable
fun SettingsSwitch(
    label: String,
    secondaryLabel: String? = null,
    disabled: Boolean = false,
    pref: Boolean,
    onPrefChange: (Boolean) -> Unit,
) {
    SettingsItem(
        modifier = Modifier.clickable(enabled = !disabled) { onPrefChange(!pref) },
        text = { Text(text = label) },
        secondaryText = {
            secondaryLabel?.let {
                Text(text = it)
            }
        }
    ) {
        // Discord turns its switches green (#23A55A), gray when off
        Switch(
            checked = pref,
            enabled = !disabled,
            onCheckedChange = { onPrefChange(!pref) },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Discord.Green,
                checkedBorderColor = Discord.Green,
                uncheckedThumbColor = Discord.TextMuted,
                uncheckedTrackColor = Discord.TextMuted.copy(alpha = 0.25f),
                uncheckedBorderColor = Color.Transparent,
            )
        )
    }
}
