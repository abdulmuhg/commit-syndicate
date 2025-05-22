package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.runtime.*
import org.commit.syndicate.commitsyndicate.ui.navigation.Screen
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }

    MainTheme {
        when (currentScreen) {
            Screen.HOME -> HomeScreen(
                onViewCartClick = {
                    currentScreen = Screen.CART
                }
            )
            Screen.CART -> CartScreen(
                onBackClick = {
                    currentScreen = Screen.HOME
                },
                onConfirmOrder = {
                    currentScreen = Screen.ORDER_CONFIRMATION
                }
            )
            Screen.ORDER_CONFIRMATION -> OrderConfirmationScreen(
                onBackToHome = {
                    currentScreen = Screen.HOME
                }
            )
        }
    }
} 