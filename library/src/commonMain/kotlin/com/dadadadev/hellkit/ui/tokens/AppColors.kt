package com.dadadadev.hellkit.ui.tokens

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class AppColors(
    val primary: Color,
    val onPrimary: Color,
    val secondary: Color,
    val onSecondary: Color,
    val background: Color,
    val onBackground: Color,
    val surface: Color,
    val onSurface: Color,
    val surfaceVariant: Color,
    val onSurfaceVariant: Color,
    val outline: Color,
    val error: Color,
    val onError: Color,
)

val LightAppColors = AppColors(
    primary = Color(0xFF0F6B5F),
    onPrimary = Color.White,
    secondary = Color(0xFF6E5C00),
    onSecondary = Color.White,
    background = Color(0xFFFAFCFB),
    onBackground = Color(0xFF181C1B),
    surface = Color.White,
    onSurface = Color(0xFF181C1B),
    surfaceVariant = Color(0xFFE4ECE9),
    onSurfaceVariant = Color(0xFF3F4946),
    outline = Color(0xFF6F7976),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
)

val DarkAppColors = AppColors(
    primary = Color(0xFF7DD7C8),
    onPrimary = Color(0xFF003731),
    secondary = Color(0xFFE5C64A),
    onSecondary = Color(0xFF3A3000),
    background = Color(0xFF101413),
    onBackground = Color(0xFFE0E3E1),
    surface = Color(0xFF181C1B),
    onSurface = Color(0xFFE0E3E1),
    surfaceVariant = Color(0xFF3F4946),
    onSurfaceVariant = Color(0xFFC3CCC9),
    outline = Color(0xFF89938F),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)
