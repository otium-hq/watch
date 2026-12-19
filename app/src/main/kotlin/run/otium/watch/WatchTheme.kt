package run.otium.watch

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Reason: watch tokens from otium/designs/wger-metrics/tokens.json — OLED black ground.
private val WATCH_COLORS =
    darkColorScheme(
        primary = Color(0xFF7FB2FF),
        onPrimary = Color(0xFF000000),
        background = Color(0xFF000000),
        onBackground = Color(0xFFFFFFFF),
        surface = Color(0xFF0A0D12),
        onSurface = Color(0xFFFFFFFF),
        onSurfaceVariant = Color(0xFFB9C2CC),
        outline = Color(0xFF2E3A47),
    )

/** Applies the watch colour tokens to Material3 components. */
@Composable
fun WatchTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = WATCH_COLORS, content = content)
}
