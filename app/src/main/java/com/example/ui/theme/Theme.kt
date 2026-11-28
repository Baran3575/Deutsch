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
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class AppThemeMode(val label: String) {
    SYSTEM("Sistem"),
    LIGHT("Açık"),
    DARK("Koyu")
}

@Immutable
data class HalloExtendedColors(
    val isDark: Boolean,
    val emeraldText: Color,
    val cobaltText: Color,
    val amberText: Color,
    val flameText: Color,
    val crimsonText: Color,
    val emeraldContainer: Color,
    val cobaltContainer: Color,
    val amberContainer: Color,
    val crimsonContainer: Color,
    val mascotSurface: Color,
    val articleDer: Color,
    val articleDie: Color,
    val articleDas: Color
)

private val LightExtendedColors = HalloExtendedColors(
    isDark = false,
    emeraldText = FeatherGreenDark,
    cobaltText = SkyBlueDark,
    amberText = BeeGoldDark,
    flameText = FlameOrangeDark,
    crimsonText = CardinalRedDark,
    emeraldContainer = FeatherGreenLight,
    cobaltContainer = SkyBlueLight,
    amberContainer = BeeGoldLight,
    crimsonContainer = CardinalRedLight,
    mascotSurface = Color(0xFFF2FBF5),
    articleDer = ArticleDerColor,
    articleDie = ArticleDieColor,
    articleDas = ArticleDasColor
)

private val DarkExtendedColors = HalloExtendedColors(
    isDark = true,
    emeraldText = EmeraldBright,
    cobaltText = CobaltBright,
    amberText = AmberBright,
    flameText = FlameBright,
    crimsonText = CrimsonBright,
    emeraldContainer = Color(0xFF0E2E1B),
    cobaltContainer = Color(0xFF102544),
    amberContainer = Color(0xFF332206),
    crimsonContainer = Color(0xFF3A1418),
    mascotSurface = Color(0xFF15261D),
    articleDer = CobaltBright,
    articleDie = CrimsonBright,
    articleDas = EmeraldBright
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

val MaterialTheme.extendedColors: HalloExtendedColors
    @Composable
    @ReadOnlyComposable
    get() = LocalExtendedColors.current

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
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
