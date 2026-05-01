package com.roadrescue.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand Colors
val OrangeRed = Color(0xFFFF4500)
val DeepOrange = Color(0xFFFF6B35)
val DarkNavy = Color(0xFF0D1B2A)
val MidnightBlue = Color(0xFF1B2838)
val SlateGray = Color(0xFF2E3D4F)
val LightOrange = Color(0xFFFFAB76)
val SoftWhite = Color(0xFFF5F5F5)
val CardDark = Color(0xFF1E2D3D)

private val DarkColorScheme = darkColorScheme(
    primary = OrangeRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF8B2500),
    onPrimaryContainer = Color(0xFFFFDBCE),
    secondary = DeepOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF5C1A00),
    onSecondaryContainer = LightOrange,
    background = DarkNavy,
    onBackground = SoftWhite,
    surface = MidnightBlue,
    onSurface = SoftWhite,
    surfaceVariant = SlateGray,
    onSurfaceVariant = Color(0xFFBBC8D4),
    outline = Color(0xFF52606D),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

private val LightColorScheme = lightColorScheme(
    primary = OrangeRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFDBCE),
    onPrimaryContainer = Color(0xFF3A0A00),
    secondary = DeepOrange,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDBCE),
    onSecondaryContainer = Color(0xFF3A0A00),
    background = SoftWhite,
    onBackground = Color(0xFF1A1C1E),
    surface = Color.White,
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFF0F4F8),
    onSurfaceVariant = Color(0xFF42474E),
    outline = Color(0xFF72787F)
)

@Composable
fun RoadRescueTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
