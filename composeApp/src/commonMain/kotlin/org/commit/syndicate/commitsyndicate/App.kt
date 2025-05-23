package org.commit.syndicate.commitsyndicate

import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.state.rememberSnackbarManager
import org.commit.syndicate.commitsyndicate.ui.Screen
import org.commit.syndicate.commitsyndicate.ui.screens.CartScreen
import org.commit.syndicate.commitsyndicate.ui.screens.HomeScreen
import org.commit.syndicate.commitsyndicate.ui.screens.OrderConfirmationScreen
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme
import org.commit.syndicate.commitsyndicate.viewmodel.MenuViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    val cartState = remember { CartState() }
    val viewModel = remember { MenuViewModel() }
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarManager = rememberSnackbarManager(snackbarHostState)

    MainTheme {
        androidx.compose.material3.Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            }
        ) { padding ->
            when (currentScreen) {
                Screen.HOME -> HomeScreen(
                    viewModel = viewModel,
                    onViewCartClick = {
                        currentScreen = Screen.CART
                    },
                    cartState = cartState,
                    snackbarManager = snackbarManager
                )
                Screen.CART -> CartScreen(
                    onBackClick = {
                        currentScreen = Screen.HOME
                    },
                    onCheckoutClick = {
                        cartState.clear()
                        currentScreen = Screen.ORDER_CONFIRMATION
                    },
                    cartState = cartState,
                    snackbarManager = snackbarManager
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

//    if (isCartVisible) {
//        CartScreen(
//            onBackClick = { isCartVisible = false },
//            onCheckoutClick = {
//                cartState.clear()
//                isCartVisible = false
//            },
//            cartState = cartState
//        )
//    } else {
//        HomeScreen(
//            viewModel = viewModel,
//            cartState = cartState,
//            onViewCartClick = { isCartVisible = true },
//        )
//    }


}