package app.revenge.manager.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import app.revenge.manager.R
import androidx.compose.ui.unit.dp
import app.revenge.manager.domain.manager.PreferenceManager
import app.revenge.manager.domain.manager.Theme
import org.koin.androidx.compose.get

/** Discord Android corner radii: cards 16, sheets 16 on top. */
val DiscordShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun RevengeManagerTheme(
    content: @Composable () -> Unit
) {
    val prefs = get<PreferenceManager>()
    val darkTheme = when (prefs.theme) {
        Theme.SYSTEM -> isSystemInDarkTheme()
        Theme.DARK -> true
        Theme.LIGHT -> false
    }

    val colorScheme = if (darkTheme) DiscordDarkColors else DiscordLightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = buildTypography(rememberAppFont()),
        shapes = DiscordShapes,
        content = content
    )
}

/**
 * gg sans, loaded up front. If a phone can't load the font files, the app keeps working with the
 * system font instead of closing on start.
 */
@Composable
private fun rememberAppFont(): FontFamily {
    val context = LocalContext.current
    return remember(context) {
        runCatching {
            // Checked now, so a font this phone can't read falls back here instead of breaking the first text
            fun load(id: Int, weight: FontWeight): Font {
                val fd = context.resources.openRawResourceFd(id)?.parcelFileDescriptor ?: error("no font")
                check(android.graphics.Typeface.Builder(fd.fileDescriptor).build() != null) { "font not loadable" }
                return Font(fd, weight)
            }
            FontFamily(
                load(R.font.ggsans_regular, FontWeight.Normal),
                load(R.font.ggsans_medium, FontWeight.Medium),
                load(R.font.ggsans_semibold, FontWeight.SemiBold),
                load(R.font.ggsans_bold, FontWeight.Bold),
            )
        }.onFailure { android.util.Log.w("GgSans", "falling back to the system font", it) }.getOrNull() ?: FontFamily.Default
    }
}
