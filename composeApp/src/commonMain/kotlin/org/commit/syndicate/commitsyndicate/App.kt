package org.commit.syndicate.commitsyndicate

import androidx.compose.runtime.*
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.ui.screens.CartScreen
import org.commit.syndicate.commitsyndicate.ui.screens.HomeScreen
import org.commit.syndicate.commitsyndicate.viewmodel.MenuViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    var isCartVisible by remember { mutableStateOf(false) }
    val cartState = remember { CartState() }
    val viewModel = remember { MenuViewModel() }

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