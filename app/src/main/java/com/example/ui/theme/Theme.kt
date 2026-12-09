package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class OrvaleSemanticColors(
    val accent: Color,
    val onAccent: Color,
    val accentInk: Color,
    val ink: Color,
    val onInk: Color,
    val border: Color,
    val mutedForeground: Color,
    val heroLime: Color,
    val heroBlue: Color,
    val heroLightBlue: Color,
    val pillTop: Color,
    val pillBottom: Color,
    val pillBorder: Color,
    val pillText: Color,
    val isDark: Boolean,
)

private val LightSemanticColors = OrvaleSemanticColors(
    accent = OrvaleLightAccent,
    onAccent = OrvaleLightAccentForeground,
    accentInk = OrvaleLightAccentInk,
    ink = OrvaleInk,
    onInk = OrvaleInkForeground,
    border = OrvaleLightBorder,
    mutedForeground = OrvaleLightMutedForeground,
    heroLime = OrvaleHeroLime,
    heroBlue = OrvaleHeroBlue,
    heroLightBlue = OrvaleHeroLightBlue,
    pillTop = OrvalePillDarkTop,
    pillBottom = OrvalePillDarkBottom,
    pillBorder = OrvalePillBorder,
    pillText = OrvalePillText,
    isDark = false,
)

private val DarkSemanticColors = OrvaleSemanticColors(
    accent = OrvaleDarkAccent,
    onAccent = OrvaleDarkAccentForeground,
    accentInk = OrvaleDarkAccentInk,
    ink = OrvaleInk,
    onInk = OrvaleInkForeground,
    border = OrvaleDarkBorder,
    mutedForeground = OrvaleDarkMutedForeground,
    heroLime = OrvaleHeroLime,
    heroBlue = OrvaleHeroBlue,
    heroLightBlue = OrvaleHeroLightBlue,
    pillTop = OrvalePillDarkTop,
    pillBottom = OrvalePillDarkBottom,
    pillBorder = OrvalePillBorder,
    pillText = OrvalePillText,
    isDark = true,
)

val LocalOrvaleColors = staticCompositionLocalOf { LightSemanticColors }

private val LightColorScheme = lightColorScheme(
    primary = OrvaleLightForeground,
    onPrimary = Color.White,
    primaryContainer = OrvaleLightAccent,
    onPrimaryContainer = OrvaleLightAccentForeground,
    secondary = OrvaleLightSecondary,
    onSecondary = OrvaleLightForeground,
    secondaryContainer = OrvaleLightSecondary,
    onSecondaryContainer = OrvaleLightForeground,
    tertiary = OrvaleLightAccentInk,
    onTertiary = Color.White,
    background = OrvaleLightBackground,
    onBackground = OrvaleLightForeground,
    surface = OrvaleLightCard,
    onSurface = OrvaleLightForeground,
    surfaceVariant = OrvaleLightSecondary,
    onSurfaceVariant = OrvaleLightMutedForeground,
    outline = OrvaleLightBorder,
    outlineVariant = OrvaleLightBorder,
    error = OrvaleDestructiveLight,
    onError = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary = OrvaleDarkForeground,
    onPrimary = OrvaleDarkBackground,
    primaryContainer = OrvaleDarkAccent,
    onPrimaryContainer = OrvaleDarkAccentForeground,
    secondary = OrvaleDarkSecondary,
    onSecondary = OrvaleDarkForeground,
    secondaryContainer = OrvaleDarkSecondary,
    onSecondaryContainer = OrvaleDarkForeground,
    tertiary = OrvaleDarkAccentInk,
    onTertiary = OrvaleDarkBackground,
    background = OrvaleDarkBackground,
    onBackground = OrvaleDarkForeground,
    surface = OrvaleDarkCard,
    onSurface = OrvaleDarkForeground,
    surfaceVariant = OrvaleDarkSecondary,
    onSurfaceVariant = OrvaleDarkMutedForeground,
    outline = OrvaleDarkBorder,
    outlineVariant = OrvaleDarkBorder,
    error = OrvaleDestructiveDark,
    onError = OrvaleDarkBackground,
)

private val OrvaleShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
)

@Composable
fun OrvaleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val semanticColors = if (darkTheme) DarkSemanticColors else LightSemanticColors

    CompositionLocalProvider(LocalOrvaleColors provides semanticColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = OrvaleTypography,
            shapes = OrvaleShapes,
            content = content,
        )
    }
}
