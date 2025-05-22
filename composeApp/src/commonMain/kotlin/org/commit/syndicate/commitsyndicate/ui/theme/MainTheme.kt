package org.commit.syndicate.commitsyndicate.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Define our yiros shop color scheme
private val BrandPrimaryColor = Color(0xFF7CB9E8)  // Light blue from the design
private val BrandSecondaryColor = Color(0xFF333333)  // Dark gray
private val Background = Color(0xFFF5F5F5)  // Light gray background
private val Surface = Color(0xFFFFFFFF)  // White surfaces

private val MainColorScheme = lightColorScheme(
    primary = BrandPrimaryColor,
    onPrimary = Color.White,
    secondary = BrandSecondaryColor,
    onSecondary = Color.White,
    background = Background,
    onBackground = BrandSecondaryColor,
    surface = Surface,
    onSurface = BrandSecondaryColor
)

@Composable
fun MainTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MainColorScheme,
        content = content
    )
} 