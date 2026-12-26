package com.example.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

enum class ReaderThemeMode(val label: String, val subtitle: String) {
    LIGHT("Emerald", "Day"),
    SEPIA("Sepia", "Paper"),
    NIGHT("Night", "Dark")
}

@Immutable
data class ArRaheeqColors(
    val goldAccent: Color,
    val goldText: Color,
    val goldContainer: Color,
    val goldBorder: Color,
    val partBadgeBg: Color,
    val partBadgeText: Color,
    val completedGreen: Color,
    val lastSeenBg: Color,
    val lastSeenText: Color,
    val quoteSurface: Color,
    val paperSurface: Color,
    val isDark: Boolean
)

private val LightArRaheeqColors = ArRaheeqColors(
    goldAccent = GoldAccent,
    goldText = GoldDark,
    goldContainer = LightGoldContainer,
    goldBorder = LightGoldBorder,
    partBadgeBg = LightPartBadgeBg,
    partBadgeText = LightPartBadgeText,
    completedGreen = LightCompletedGreen,
    lastSeenBg = LightLastSeenBg,
    lastSeenText = LightLastSeenText,
    quoteSurface = LightQuoteSurface,
    paperSurface = LightPaperSurface,
    isDark = false
)

private val SepiaArRaheeqColors = ArRaheeqColors(
    goldAccent = SepiaGold,
    goldText = SepiaGold,
    goldContainer = SepiaGoldContainer,
    goldBorder = SepiaGoldBorder,
    partBadgeBg = SepiaPartBadgeBg,
    partBadgeText = SepiaPartBadgeText,
    completedGreen = SepiaCompletedGreen,
    lastSeenBg = SepiaLastSeenBg,
    lastSeenText = SepiaLastSeenText,
    quoteSurface = SepiaQuoteSurface,
    paperSurface = SepiaPaperSurface,
    isDark = false
)

private val NightArRaheeqColors = ArRaheeqColors(
    goldAccent = GoldNight,
    goldText = GoldNight,
    goldContainer = NightGoldContainer,
    goldBorder = NightGoldBorder,
    partBadgeBg = NightPartBadgeBg,
    partBadgeText = NightPartBadgeText,
    completedGreen = NightCompletedGreen,
    lastSeenBg = NightLastSeenBg,
    lastSeenText = NightLastSeenText,
    quoteSurface = NightQuoteSurface,
    paperSurface = NightPaperSurface,
    isDark = true
)

val LocalArRaheeqColors = staticCompositionLocalOf { LightArRaheeqColors }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimaryMid,
    onPrimary = Color.White,
    primaryContainer = EmeraldContainer,
    onPrimaryContainer = OnEmeraldContainer,
    secondary = GoldDark,
    onSecondary = Color.White,
    secondaryContainer = LightGoldContainer,
    onSecondaryContainer = Color(0xFF332000),
    background = LightBg,
    onBackground = LightTextPrimary,
    surface = LightSurface,
    onSurface = LightTextPrimary,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightTextSecondary,
    outline = LightBorder
)

private val SepiaColorScheme = lightColorScheme(
    primary = SepiaPrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFEBD8B8),
    onPrimaryContainer = Color(0xFF281804),
    secondary = SepiaGold,
    onSecondary = Color.White,
    secondaryContainer = SepiaGoldContainer,
    onSecondaryContainer = Color(0xFF302008),
    background = SepiaBg,
    onBackground = SepiaTextPrimary,
    surface = SepiaSurface,
    onSurface = SepiaTextPrimary,
    surfaceVariant = SepiaSurfaceVariant,
    onSurfaceVariant = SepiaTextSecondary,
    outline = SepiaBorder
)

private val NightColorScheme = darkColorScheme(
    primary = GoldNight,
    onPrimary = NightBg,
    primaryContainer = EmeraldPrimaryDark,
    onPrimaryContainer = GoldLight,
    secondary = NightPrimary,
    onSecondary = Color(0xFF061B10),
    secondaryContainer = NightSurfaceVariant,
    onSecondaryContainer = NightTextPrimary,
    background = NightBg,
    onBackground = NightTextPrimary,
    surface = NightSurface,
    onSurface = NightTextPrimary,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightTextSecondary,
    outline = NightBorder
)

@Composable
fun ArRaheeqTheme(
    themeMode: ReaderThemeMode = ReaderThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    val (colorScheme: ColorScheme, extraColors: ArRaheeqColors) = when (themeMode) {
        ReaderThemeMode.LIGHT -> LightColorScheme to LightArRaheeqColors
        ReaderThemeMode.SEPIA -> SepiaColorScheme to SepiaArRaheeqColors
        ReaderThemeMode.NIGHT -> NightColorScheme to NightArRaheeqColors
    }

    CompositionLocalProvider(LocalArRaheeqColors provides extraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            content = content
        )
    }
}
