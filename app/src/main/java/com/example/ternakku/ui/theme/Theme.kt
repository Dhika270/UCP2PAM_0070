package com.example.ternakku.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = HijauTua,
    onPrimary = Color.White,
    primaryContainer = HijauMuda,
    onPrimaryContainer = Color(0xFF0B2F1C),
    secondary = Jerami,
    onSecondary = Color.White,
    secondaryContainer = JeramiMuda,
    onSecondaryContainer = Color(0xFF4A3000),
    tertiary = Tanah,
    background = Krem,
    onBackground = TeksGelap,
    surface = Color.White,
    onSurface = TeksGelap,
    surfaceVariant = Color(0xFFEDE8DA),
    onSurfaceVariant = Color(0xFF5A5F55),
    outline = Color(0xFFB9B5A6),
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFFBE0DD),
    onErrorContainer = Color(0xFF410E0B)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8FD3A5),
    onPrimary = Color(0xFF00391E),
    primaryContainer = Color(0xFF14472D),
    onPrimaryContainer = HijauMuda,
    secondary = Color(0xFFF0C26B),
    onSecondary = Color(0xFF402B00),
    secondaryContainer = Color(0xFF5C4100),
    onSecondaryContainer = JeramiMuda,
    tertiary = Color(0xFFD9BFA3),
    background = Color(0xFF111A14),
    onBackground = Color(0xFFE3E8E1),
    surface = Color(0xFF18231C),
    onSurface = Color(0xFFE3E8E1),
    surfaceVariant = Color(0xFF28352C),
    onSurfaceVariant = Color(0xFFBCC7BD),
    outline = Color(0xFF8A968C),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF601410),
    onErrorContainer = Color(0xFFF9DEDC)
)

private val TernakKuShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

@Composable
fun TernakKuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = TernakKuTypography,
        shapes = TernakKuShapes,
        content = content
    )
}
