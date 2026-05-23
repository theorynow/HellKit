package com.dadadadev.hellkit.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import com.dadadadev.hellkit.ui.tokens.AppColors
import com.dadadadev.hellkit.ui.tokens.AppShapes
import com.dadadadev.hellkit.ui.tokens.AppSpacing
import com.dadadadev.hellkit.ui.tokens.AppTypography
import com.dadadadev.hellkit.ui.tokens.DarkAppColors
import com.dadadadev.hellkit.ui.tokens.DefaultAppShapes
import com.dadadadev.hellkit.ui.tokens.DefaultAppSpacing
import com.dadadadev.hellkit.ui.tokens.DefaultAppTypography
import com.dadadadev.hellkit.ui.tokens.LightAppColors
import com.dadadadev.hellkit.ui.tokens.toMaterialTypography

object AppTheme {
    val colors: AppColors
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current

    val spacing: AppSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalAppSpacing.current

    val shapes: AppShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalAppShapes.current

    val typography: AppTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current
}

private val LocalAppColors = staticCompositionLocalOf { LightAppColors }
private val LocalAppSpacing = staticCompositionLocalOf { DefaultAppSpacing }
private val LocalAppShapes = staticCompositionLocalOf { DefaultAppShapes }
private val LocalAppTypography = staticCompositionLocalOf { DefaultAppTypography }

@Composable
fun AppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    colors: AppColors = if (darkTheme) DarkAppColors else LightAppColors,
    spacing: AppSpacing = DefaultAppSpacing,
    shapes: AppShapes = DefaultAppShapes,
    typography: AppTypography = DefaultAppTypography,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalAppSpacing provides spacing,
        LocalAppShapes provides shapes,
        LocalAppTypography provides typography,
    ) {
        MaterialTheme(
            colorScheme = colors.toColorScheme(darkTheme),
            typography = typography.toMaterialTypography(),
            content = content,
        )
    }
}

private fun AppColors.toColorScheme(darkTheme: Boolean): ColorScheme {
    return if (darkTheme) {
        darkColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = surfaceVariant,
            onPrimaryContainer = onSurfaceVariant,
            inversePrimary = primary,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = surfaceVariant,
            onSecondaryContainer = onSurfaceVariant,
            tertiary = secondary,
            onTertiary = onSecondary,
            tertiaryContainer = surfaceVariant,
            onTertiaryContainer = onSurfaceVariant,
            background = background,
            onBackground = onBackground,
            surface = surface,
            onSurface = onSurface,
            surfaceVariant = surfaceVariant,
            onSurfaceVariant = onSurfaceVariant,
            surfaceTint = primary,
            inverseSurface = onSurface,
            inverseOnSurface = surface,
            error = error,
            onError = onError,
            errorContainer = error,
            onErrorContainer = onError,
            outline = outline,
            outlineVariant = surfaceVariant,
            scrim = Color.Black,
            surfaceBright = surface,
            surfaceDim = background,
            surfaceContainer = surface,
            surfaceContainerHigh = surfaceVariant,
            surfaceContainerHighest = surfaceVariant,
            surfaceContainerLow = surface,
            surfaceContainerLowest = background,
            primaryFixed = primary,
            primaryFixedDim = primary,
            onPrimaryFixed = onPrimary,
            onPrimaryFixedVariant = onPrimary,
            secondaryFixed = secondary,
            secondaryFixedDim = secondary,
            onSecondaryFixed = onSecondary,
            onSecondaryFixedVariant = onSecondary,
            tertiaryFixed = secondary,
            tertiaryFixedDim = secondary,
            onTertiaryFixed = onSecondary,
            onTertiaryFixedVariant = onSecondary,
        )
    } else {
        lightColorScheme(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = surfaceVariant,
            onPrimaryContainer = onSurfaceVariant,
            inversePrimary = primary,
            secondary = secondary,
            onSecondary = onSecondary,
            secondaryContainer = surfaceVariant,
            onSecondaryContainer = onSurfaceVariant,
            tertiary = secondary,
            onTertiary = onSecondary,
            tertiaryContainer = surfaceVariant,
            onTertiaryContainer = onSurfaceVariant,
            background = background,
            onBackground = onBackground,
            surface = surface,
            onSurface = onSurface,
            surfaceVariant = surfaceVariant,
            onSurfaceVariant = onSurfaceVariant,
            surfaceTint = primary,
            inverseSurface = onSurface,
            inverseOnSurface = surface,
            error = error,
            onError = onError,
            errorContainer = error,
            onErrorContainer = onError,
            outline = outline,
            outlineVariant = surfaceVariant,
            scrim = Color.Black,
            surfaceBright = surface,
            surfaceDim = background,
            surfaceContainer = surface,
            surfaceContainerHigh = surfaceVariant,
            surfaceContainerHighest = surfaceVariant,
            surfaceContainerLow = surface,
            surfaceContainerLowest = background,
            primaryFixed = primary,
            primaryFixedDim = primary,
            onPrimaryFixed = onPrimary,
            onPrimaryFixedVariant = onPrimary,
            secondaryFixed = secondary,
            secondaryFixedDim = secondary,
            onSecondaryFixed = onSecondary,
            onSecondaryFixedVariant = onSecondary,
            tertiaryFixed = secondary,
            tertiaryFixedDim = secondary,
            onTertiaryFixed = onSecondary,
            onTertiaryFixedVariant = onSecondary,
        )
    }
}
