package app.revenge.manager.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Discord's own palette, taken from the Android app's dark and light themes. */
object Discord {
    // Brand
    val Blurple = Color(0xFF5865F2)
    val BlurpleHover = Color(0xFF4752C4)
    val BlurpleActive = Color(0xFF3C45A5)

    // Dark theme surfaces
    val BgPrimary = Color(0xFF313338)      // chat / main background
    val BgSecondary = Color(0xFF2B2D31)    // cards, channel list
    val BgTertiary = Color(0xFF1E1F22)     // sidebars, inputs
    val BgModal = Color(0xFF111214)        // darkest layer
    val Border = Color(0xFF3F4147)

    // Dark theme text
    val TextPrimary = Color(0xFFF2F3F5)
    val TextSecondary = Color(0xFFB5BAC1)
    val TextMuted = Color(0xFF949BA4)

    // Status
    val Green = Color(0xFF23A55A)          // switches, online
    val GreenHover = Color(0xFF1F9450)
    val Red = Color(0xFFDA373C)

    // Light theme surfaces
    val LightBgPrimary = Color(0xFFFFFFFF)
    val LightBgSecondary = Color(0xFFF2F3F5)
    val LightBgTertiary = Color(0xFFE3E5E8)
    val LightBorder = Color(0xFFE3E5E8)
    val LightTextPrimary = Color(0xFF313338)
    val LightTextSecondary = Color(0xFF5C5E66)
}

val DiscordDarkColors = darkColorScheme(
    primary = Discord.Blurple,
    onPrimary = Color.White,
    primaryContainer = Discord.BlurpleHover,
    onPrimaryContainer = Color.White,
    inversePrimary = Discord.Blurple,
    secondary = Discord.Green,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF2A3A30),
    onSecondaryContainer = Color(0xFFC7F0D5),
    tertiary = Discord.Blurple,
    onTertiary = Color.White,
    tertiaryContainer = Discord.BlurpleHover,
    onTertiaryContainer = Color.White,
    background = Discord.BgPrimary,
    onBackground = Discord.TextPrimary,
    surface = Discord.BgPrimary,
    onSurface = Discord.TextPrimary,
    surfaceVariant = Discord.BgSecondary,
    onSurfaceVariant = Discord.TextSecondary,
    surfaceTint = Discord.Blurple,
    inverseSurface = Discord.TextPrimary,
    inverseOnSurface = Discord.BgPrimary,
    error = Discord.Red,
    onError = Color.White,
    errorContainer = Color(0xFF5C1A1C),
    onErrorContainer = Color(0xFFFFD6D6),
    outline = Discord.Border,
    outlineVariant = Discord.Border,
    scrim = Color(0x99000000),
    surfaceBright = Color(0xFF35373C),
    surfaceDim = Discord.BgTertiary,
    surfaceContainerLowest = Discord.BgModal,
    surfaceContainerLow = Discord.BgTertiary,
    surfaceContainer = Discord.BgSecondary,
    surfaceContainerHigh = Discord.BgSecondary,
    surfaceContainerHighest = Color(0xFF383A40),
)

val DiscordLightColors = lightColorScheme(
    primary = Discord.Blurple,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDADCFD),
    onPrimaryContainer = Color(0xFF1D2070),
    inversePrimary = Color(0xFFA5ACF8),
    secondary = Discord.Green,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD3F1DE),
    onSecondaryContainer = Color(0xFF0B3B21),
    tertiary = Discord.Blurple,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE8EAFD),
    onTertiaryContainer = Discord.BlurpleActive,
    background = Discord.LightBgPrimary,
    onBackground = Discord.LightTextPrimary,
    surface = Discord.LightBgPrimary,
    onSurface = Discord.LightTextPrimary,
    surfaceVariant = Discord.LightBgSecondary,
    onSurfaceVariant = Discord.LightTextSecondary,
    surfaceTint = Discord.Blurple,
    inverseSurface = Discord.LightTextPrimary,
    inverseOnSurface = Discord.LightBgPrimary,
    error = Discord.Red,
    onError = Color.White,
    errorContainer = Color(0xFFFFE0E1),
    onErrorContainer = Color(0xFF5C1A1C),
    outline = Color(0xFFD0D2D8),
    outlineVariant = Discord.LightBorder,
    scrim = Color(0x66000000),
    surfaceBright = Color.White,
    surfaceDim = Discord.LightBgSecondary,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = Color(0xFFFAFAFA),
    surfaceContainer = Discord.LightBgSecondary,
    surfaceContainerHigh = Discord.LightBgSecondary,
    surfaceContainerHighest = Discord.LightBgTertiary,
)
