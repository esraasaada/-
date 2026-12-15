package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val ChemDarkColorScheme = darkColorScheme(
    primary = NightPrimary,
    onPrimary = NightOnPrimary,
    primaryContainer = NightPrimaryContainer,
    onPrimaryContainer = NightOnPrimaryContainer,
    secondary = NightSecondary,
    onSecondary = NightOnSecondary,
    secondaryContainer = NightSecondaryContainer,
    onSecondaryContainer = NightOnSecondaryContainer,
    tertiary = NightTertiary,
    onTertiary = NightOnTertiary,
    tertiaryContainer = NightTertiaryContainer,
    onTertiaryContainer = NightOnTertiaryContainer,
    background = NightBackground,
    onBackground = NightOnBackground,
    surface = NightSurface,
    onSurface = NightOnSurface,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightOnSurfaceVariant,
    outline = NightOutline,
    error = NightError
)

private val ChemLightColorScheme = lightColorScheme(
    primary = DayPrimary,
    onPrimary = DayOnPrimary,
    primaryContainer = DayPrimaryContainer,
    onPrimaryContainer = DayOnPrimaryContainer,
    secondary = DaySecondary,
    onSecondary = DayOnSecondary,
    secondaryContainer = DaySecondaryContainer,
    onSecondaryContainer = DayOnSecondaryContainer,
    tertiary = DayTertiary,
    onTertiary = DayOnTertiary,
    tertiaryContainer = DayTertiaryContainer,
    onTertiaryContainer = DayOnTertiaryContainer,
    background = DayBackground,
    onBackground = DayOnBackground,
    surface = DaySurface,
    onSurface = DayOnSurface,
    surfaceVariant = DaySurfaceVariant,
    onSurfaceVariant = DayOnSurfaceVariant,
    outline = DayOutline,
    error = DayError
)

private val ChemHighContrastLightColorScheme = lightColorScheme(
    primary = HighContrastLightPrimary,
    onPrimary = Color.White,
    primaryContainer = DayPrimaryContainer,
    onPrimaryContainer = HighContrastLightOnText,
    secondary = HighContrastLightSecondary,
    onSecondary = Color.White,
    secondaryContainer = DaySecondaryContainer,
    onSecondaryContainer = HighContrastLightOnText,
    tertiary = DayTertiary,
    onTertiary = Color.White,
    background = HighContrastLightBackground,
    onBackground = HighContrastLightOnText,
    surface = HighContrastLightSurface,
    onSurface = HighContrastLightOnText,
    surfaceVariant = HighContrastLightSurfaceVariant,
    onSurfaceVariant = HighContrastLightOnText,
    outline = HighContrastLightOutline,
    error = Color(0xFFB00020)
)

private val ChemHighContrastDarkColorScheme = darkColorScheme(
    primary = HighContrastDarkPrimary,
    onPrimary = Color.Black,
    primaryContainer = NightPrimaryContainer,
    onPrimaryContainer = HighContrastDarkOnText,
    secondary = HighContrastDarkSecondary,
    onSecondary = Color.Black,
    secondaryContainer = NightSecondaryContainer,
    onSecondaryContainer = HighContrastDarkOnText,
    tertiary = NightTertiary,
    onTertiary = Color.Black,
    background = HighContrastDarkBackground,
    onBackground = HighContrastDarkOnText,
    surface = HighContrastDarkSurface,
    onSurface = HighContrastDarkOnText,
    surfaceVariant = HighContrastDarkSurfaceVariant,
    onSurfaceVariant = HighContrastDarkOnText,
    outline = HighContrastDarkOutline,
    error = Color(0xFFFF8A9B)
)

private val ChemShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun ChemUniverseTheme(
    darkTheme: Boolean = false,
    isArabic: Boolean = false,
    highContrast: Boolean = false,
    fontScale: Float = 1.0f,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        highContrast && darkTheme -> ChemHighContrastDarkColorScheme
        highContrast && !darkTheme -> ChemHighContrastLightColorScheme
        darkTheme -> ChemDarkColorScheme
        else -> ChemLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = chemTypography(isArabic = isArabic, fontScale = fontScale),
        shapes = ChemShapes,
        content = content
    )
}
