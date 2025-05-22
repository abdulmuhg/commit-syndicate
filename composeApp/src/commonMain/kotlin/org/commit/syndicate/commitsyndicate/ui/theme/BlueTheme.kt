package org.commit.syndicate.commitsyndicate.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val blueColorTheme = lightColorScheme(
    primary = Color(0xFF3B82F6),
    surface = Color.White,
    background = Color(0xFFF8FAFC),
    onSurface = Color(0xFF1E293B),
    onBackground = Color(0xFF1E293B)
)

@Composable
fun BlueTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = blueColorTheme,
        content = content
    )
}