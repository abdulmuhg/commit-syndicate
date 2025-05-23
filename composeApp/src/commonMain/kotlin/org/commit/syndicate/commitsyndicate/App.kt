package org.commit.syndicate.commitsyndicate

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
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
    var currentScreen by remember { mutableStateOf<Screen>(Screen.HOME) }
    val cartState = remember { CartState() }
    val viewModel = remember { MenuViewModel() }
    val snackbarHostState = remember { SnackbarHostState() }
    val snackbarManager = rememberSnackbarManager(snackbarHostState)

    // Track previous screen to determine animation direction
    var previousScreen by remember { mutableStateOf<Screen?>(null) }
    
    // Track if we're currently animating
    var isAnimating by remember { mutableStateOf(false) }
    
    // Determine if we're moving forward or backward in the navigation
    val isForward = when {
        previousScreen == Screen.HOME && currentScreen == Screen.CART -> true
        previousScreen == Screen.CART && currentScreen == Screen.ORDER_CONFIRMATION -> true
        else -> false
    }

    // Calculate the target offset based on the screen width (assuming 100.dp as an example)
    val targetOffset = if (isAnimating) {
        if (isForward) -100.dp else 100.dp
    } else {
        0.dp
    }

    // Animate the offset
    val offset by animateDpAsState(
        targetValue = targetOffset,
        animationSpec = tween(300),
        label = "screen transition",
        finishedListener = {
            isAnimating = false
        }
    )

    MainTheme {
        androidx.compose.material3.Scaffold(
            snackbarHost = {
                SnackbarHost(hostState = snackbarHostState)
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .offset(x = offset)
            ) {
                when (currentScreen) {
                    Screen.HOME -> HomeScreen(
                        viewModel = viewModel,
                        onViewCartClick = {
                            previousScreen = currentScreen
                            isAnimating = true
                            currentScreen = Screen.CART
                        },
                        cartState = cartState,
                        snackbarManager = snackbarManager
                    )
                    Screen.CART -> CartScreen(
                        onBackClick = {
                            previousScreen = currentScreen
                            isAnimating = true
                            currentScreen = Screen.HOME
                        },
                        onCheckoutClick = {
                            previousScreen = currentScreen
                            isAnimating = true
                            cartState.clear()
                            currentScreen = Screen.ORDER_CONFIRMATION
                        },
                        cartState = cartState,
                        snackbarManager = snackbarManager
                    )
                    Screen.ORDER_CONFIRMATION -> OrderConfirmationScreen(
                        onBackToHome = {
                            previousScreen = currentScreen
                            isAnimating = true
                            cartState.clear()
                            currentScreen = Screen.HOME
                        }
                    )
                }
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