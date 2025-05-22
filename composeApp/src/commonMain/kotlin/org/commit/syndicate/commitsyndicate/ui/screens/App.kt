package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.runtime.*
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme
import org.commit.syndicate.commitsyndicate.viewmodel.MenuViewModel

@Composable
fun App() {
    var isCartVisible by remember { mutableStateOf(false) }
    val cartState = remember { CartState() }
    val viewModel = remember { MenuViewModel() }

    MainTheme {
        if (isCartVisible) {
            CartScreen(
                onBackClick = { isCartVisible = false },
                onCheckoutClick = {
                    // TODO: Implement checkout functionality
                    cartState.clear()
                    isCartVisible = false
                },
                cartState = cartState
            )
        } else {
            HomeScreen(
                viewModel = viewModel,
                cartState = cartState,
                onViewCartClick = { isCartVisible = true }
            )
        }
    }
} 