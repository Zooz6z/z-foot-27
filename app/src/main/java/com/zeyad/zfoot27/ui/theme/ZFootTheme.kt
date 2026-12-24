package com.zeyad.zfoot27.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Stadium Broadcast palette (Anti-Generic, Zero Purple)
val ObsidianBg = Color(0xFF070B0E)
val StadiumTopGlow = Color(0xFF0B2019)
val TurfEmerald = Color(0xFF10B981)
val TurfEmeraldSoft = Color(0xFF064E3B)
val EpicGold = Color(0xFFF59E0B)
val ShowTimeCyan = Color(0xFF38BDF8)
val CardSurface = Color(0xFF10171C)
val CardElevated = Color(0xFF162027)
val GlassTintDark = Color(0xFF0B1512)
val GlassRim = Color.White.copy(alpha = 0.16f)
val TextPrimary = Color(0xFFF8FAFC)
val TextSecondary = Color(0xFF94A3B8)

private val ZFootDarkScheme = darkColorScheme(
    primary = TurfEmerald,
    onPrimary = Color.Black,
    secondary = EpicGold,
    onSecondary = Color.Black,
    tertiary = ShowTimeCyan,
    background = ObsidianBg,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = CardElevated,
    onSurfaceVariant = TextSecondary
)

@Composable
fun ZFootTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ZFootDarkScheme,
        content = content
    )
}
