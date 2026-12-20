package com.example.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val NirapodLightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = EucalyptusSecondary,
    onSecondary = EucalyptusOnSecondary,
    secondaryContainer = LichenSecondaryContainer,
    onSecondaryContainer = LichenOnSecondaryContainer,
    tertiary = OchreTertiary,
    onTertiary = OchreOnTertiary,
    tertiaryContainer = OchreTertiaryContainer,
    onTertiaryContainer = OchreOnTertiaryContainer,
    error = TerracottaError,
    onError = TerracottaOnError,
    errorContainer = TerracottaErrorContainer,
    onErrorContainer = TerracottaOnErrorContainer,
    background = AlabasterBackground,
    onBackground = PineInkOnBackground,
    surface = LinenSurface,
    onSurface = PineInkOnBackground,
    surfaceVariant = SurfaceContainerLow,
    onSurfaceVariant = MutedMossOnSurfaceVariant,
    surfaceContainerLowest = SurfaceContainerLowest,
    surfaceContainerLow = SurfaceContainerLow,
    surfaceContainer = SurfaceContainer,
    surfaceContainerHigh = SurfaceContainerHigh,
    surfaceContainerHighest = SurfaceContainerHighest,
    outline = StoneOutline,
    outlineVariant = StoneOutlineVariant,
)

private val NirapodDarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = EucalyptusSecondary,
    onSecondary = EucalyptusOnSecondary,
    tertiary = OchreTertiaryContainer,
    onTertiary = OchreOnTertiaryContainer,
    background = DarkBackground,
    onBackground = AlabasterBackground,
    surface = DarkSurface,
    onSurface = AlabasterBackground,
)

@Composable
fun NirapodTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) NirapodDarkColorScheme else NirapodLightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = NirapodTypography,
        shapes = NirapodShapes,
        content = content,
    )
}
