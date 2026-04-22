package com.tictactoe.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Neon / dark arcade palette
val NeonCyan = Color(0xFF00E5FF)
val NeonPurple = Color(0xFFD500F9)
val NeonPink = Color(0xFFFF1744)
val DarkBg = Color(0xFF0A0A1A)
val DarkSurface = Color(0xFF12122A)
val DarkCard = Color(0xFF1A1A35)
val GlowWhite = Color(0xFFE8EAFF)

private val DarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF003344),
    onPrimaryContainer = NeonCyan,
    secondary = NeonPurple,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFF2D0044),
    onSecondaryContainer = NeonPurple,
    tertiary = NeonPink,
    background = DarkBg,
    onBackground = GlowWhite,
    surface = DarkSurface,
    onSurface = GlowWhite,
    surfaceVariant = DarkCard,
    onSurfaceVariant = Color(0xFFAAAAAA),
    error = NeonPink,
    outline = Color(0xFF333366),
)

@Composable
fun TicTacToeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography(),
        content = content
    )
}
