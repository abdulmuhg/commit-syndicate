package org.commit.syndicate.commitsyndicate

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.CanvasBasedWindow
import org.commit.syndicate.commitsyndicate.ui.screens.HomeScreen

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    CanvasBasedWindow(canvasElementId = "ComposeTarget") {
        HomeScreen()
    }
}