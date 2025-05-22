package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.runtime.*
import org.commit.syndicate.commitsyndicate.ui.navigation.Screen
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme
import org.commit.syndicate.commitsyndicate.state.CartState

@Composable
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    val cartState = remember { CartState() }

    MainTheme {
        when (currentScreen) {
            Screen.HOME -> HomeScreen(
                onViewCartClick = {
                    currentScreen = Screen.CART
                },
                cartState = cartState
            )
            Screen.CART -> CartScreen(
                onBackClick = {
                    currentScreen = Screen.HOME
                },
                onConfirmOrder = {
                    currentScreen = Screen.ORDER_CONFIRMATION
                },
                cartState = cartState
            )
            Screen.ORDER_CONFIRMATION -> OrderConfirmationScreen(
                onBackToHome = {
                    cartState.clear()
                    currentScreen = Screen.HOME
                }
            )
        }
    }
} 