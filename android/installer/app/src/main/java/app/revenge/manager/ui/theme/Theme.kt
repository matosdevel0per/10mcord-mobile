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
import android.graphics.Typeface
import app.revenge.manager.R
import java.io.File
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
            // Copied out of the APK to the cache first: some builds can't open font files straight from resources
            fun file(name: String, id: Int): File {
                val f = File(context.cacheDir, "ggsans_$name.ttf")
                if (!f.exists() || f.length() == 0L) {
                    context.resources.openRawResource(id).use { input ->
                        f.outputStream().use { input.copyTo(it) }
                    }
                }
                check(Typeface.createFromFile(f) != null) { "font not loadable" }
                return f
            }
            val regular = file("regular", R.raw.ggsans_regular)
            val medium = file("medium", R.raw.ggsans_medium)
            val semibold = file("semibold", R.raw.ggsans_semibold)
            val bold = file("bold", R.raw.ggsans_bold)
            FontFamily(
                Font(regular, FontWeight.Normal),
                Font(medium, FontWeight.Medium),
                Font(semibold, FontWeight.SemiBold),
                Font(bold, FontWeight.Bold),
            )
        }.onFailure { android.util.Log.w("GgSans", "falling back to the system font", it) }.getOrNull() ?: FontFamily.Default
    }
}
