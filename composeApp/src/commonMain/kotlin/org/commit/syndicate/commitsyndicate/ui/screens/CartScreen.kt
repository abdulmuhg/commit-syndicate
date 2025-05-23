package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.commit.syndicate.commitsyndicate.model.CartItem
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.state.SnackbarManager
import kotlin.math.round

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onBackClick: () -> Unit,
    onCheckoutClick: () -> Unit,
    cartState: CartState,
    snackbarManager: SnackbarManager
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Cart") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            if (cartState.items.isEmpty()) {
                Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Your cart is empty",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            } else {
                // Cart items
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(cartState.items) { item ->
                        CartItemRow(

                            item = item,
                            onIncrement = {
                                cartState.addItem(item.dish_name, item.price)
                                snackbarManager.showMessage("Added 1 ${item.dish_name}")
                            },
                            onDecrement = {
                                cartState.removeItem(item.dish_name)
                                snackbarManager.showMessage("Remove 1 ${item.dish_name}")
                            }
                        )
                    }
                }

                // Order summary
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shadowElevation = 8.dp,
                    tonalElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Subtotal")
                            Text("$ ${cartState.subtotal.roundToTwoDecimals()}")
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Tax (10%)")
                            Text("$ ${cartState.tax.roundToTwoDecimals()}")
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "Total",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                "$ ${cartState.total.roundToTwoDecimals()}",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = onCheckoutClick,
                            modifier = Modifier.fillMaxWidth(),
                            enabled = cartState.items.isNotEmpty(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Proceed to Checkout")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(
    item: CartItem,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.dish_name,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "$ ${item.price}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(onClick = onDecrement) {
                Icon(Icons.Default.Remove, contentDescription = "Remove one")
            }
            Text(
                text = item.quantity.toString(),
                style = MaterialTheme.typography.titleMedium
            )
            IconButton(onClick = onIncrement) {
                Icon(Icons.Default.Add, contentDescription = "Add one")
            }
        }
    }
}

private fun Double.roundToTwoDecimals(): String {
    val rounded = round(this * 100) / 100
    return if (rounded == rounded.toLong().toDouble()) {
        "${rounded.toLong()}.00"
    } else {
        rounded.toString().let {
            if (it.split(".")[1].length == 1) "${it}0" else it
        }
    }
} 