package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = FeatherGreen,
    onPrimary = Color.White,
    primaryContainer = FeatherGreenContainer,
    onPrimaryContainer = FeatherGreenDark,
    secondary = SkyBlue,
    onSecondary = Color.White,
    secondaryContainer = SkyBlueLight,
    onSecondaryContainer = SkyBlueDark,
    tertiary = BeeGold,
    onTertiary = Color.White,
    tertiaryContainer = BeeGoldLight,
    onTertiaryContainer = BeeGoldDark,
    error = CardinalRed,
    onError = Color.White,
    errorContainer = CardinalRedLight,
    onErrorContainer = CardinalRedDark,
    background = PolarCanvas,
    onBackground = EelPrimaryText,
    surface = SnowSurface,
    onSurface = EelPrimaryText,
    surfaceVariant = CoolStoneVariant,
    onSurfaceVariant = WolfSecondary,
    outline = SwanBorder,
    outlineVariant = Color(0xFFC3CDD8)
)

private val DarkColorScheme = darkColorScheme(
    primary = FeatherGreen,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF10331D),
    onPrimaryContainer = FeatherGreenLight,
    secondary = SkyBlue,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF102847),
    onSecondaryContainer = SkyBlueLight,
    tertiary = BeeGold,
    onTertiary = NightCanvas,
    tertiaryContainer = Color(0xFF3A2706),
    onTertiaryContainer = BeeGoldLight,
    error = CardinalRed,
    onError = Color.White,
    errorContainer = Color(0xFF3E1518),
    onErrorContainer = CardinalRedLight,
    background = NightCanvas,
    onBackground = NightTextPrimary,
    surface = NightSurface,
    onSurface = NightTextPrimary,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightTextSecondary,
    outline = NightBorder,
    outlineVariant = Color(0xFF324652)
)

val AppShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(18.dp)
)

@Composable
fun HalloDeutschTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes,
        content = content
    )
}
