package com.tictactoe.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brighter, Android Material You inspired palette
val CyanPrimary   = Color(0xFF29B6F6)   // lighter sky blue
val PurpleAccent  = Color(0xFFCE93D8)   // soft purple
val GreenOnline   = Color(0xFF66BB6A)   // playing / online
val AmberWaiting  = Color(0xFFFFCA28)   // waiting
val RedResult     = Color(0xFFEF5350)   // loss
val SurfaceBg     = Color(0xFF0F1923)   // deep navy
val SurfaceCard   = Color(0xFF162030)   // card bg
val SurfaceElevated = Color(0xFF1E2D3D) // elevated card
val OnSurfaceHigh = Color(0xFFE8F4FD)   // primary text
val OnSurfaceMed  = Color(0xFF90A4AE)   // secondary text
val DividerColor  = Color(0xFF1E3448)

// Keep old names as aliases so existing files compile
val NeonCyan    = CyanPrimary
val NeonPurple  = PurpleAccent
val NeonPink    = RedResult
val DarkBg      = SurfaceBg
val DarkSurface = SurfaceCard
val DarkCard    = SurfaceElevated
val GlowWhite   = OnSurfaceHigh

private val ColorScheme = darkColorScheme(
    primary            = CyanPrimary,
    onPrimary          = Color(0xFF003549),
    primaryContainer   = Color(0xFF004D6B),
    onPrimaryContainer = Color(0xFFB3E5FC),
    secondary          = PurpleAccent,
    onSecondary        = Color(0xFF1A0027),
    secondaryContainer = Color(0xFF2D1B40),
    onSecondaryContainer = PurpleAccent,
    tertiary           = GreenOnline,
    background         = SurfaceBg,
    onBackground       = OnSurfaceHigh,
    surface            = SurfaceCard,
    onSurface          = OnSurfaceHigh,
    surfaceVariant     = SurfaceElevated,
    onSurfaceVariant   = OnSurfaceMed,
    error              = RedResult,
    outline            = DividerColor,
)

@Composable
fun TicTacToeTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = Typography(),
        content = content
    )
}
