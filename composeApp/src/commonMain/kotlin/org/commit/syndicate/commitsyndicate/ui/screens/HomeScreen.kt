package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.commit.syndicate.commitsyndicate.model.MenuItem
import org.commit.syndicate.commitsyndicate.model.MenuItems
import org.commit.syndicate.commitsyndicate.model.NavigationItems
import org.commit.syndicate.commitsyndicate.component.CustomNavigationDrawerItem
import org.commit.syndicate.commitsyndicate.component.MenuContent
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.state.SnackbarManager
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onViewCartClick: () -> Unit = {},
    cartState: CartState = CartState(),
    snackbarManager: SnackbarManager,
) {
    var selectedNavItem by remember { mutableStateOf(NavigationItems.items.first()) }
    var searchQuery by remember { mutableStateOf("") }
    var cartItems by remember { mutableStateOf(listOf<MenuItem>()) }

    MainTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Row(modifier = Modifier.fillMaxSize()) {
                // Navigation Drawer
                Surface(
                    modifier = Modifier
                        .width(280.dp)
                        .fillMaxHeight(),
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 1.dp
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 16.dp)
                    ) {
                        // Logo
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 20.dp)
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF1F5F9))
                        )

                        Text(
                            "Your Awesome Restaurant Menu Here!",
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        // Search
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search") },
                            modifier = Modifier
                                .padding(horizontal = 20.dp)
                                .fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                                )
                            },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                unfocusedBorderColor = Color(0xFFE2E8F0),
                                focusedBorderColor = MaterialTheme.colorScheme.primary
                            )
                        )

                        Spacer(Modifier.height(24.dp))

                        // Navigation Items
                        NavigationItems.items.forEach { item ->
                            CustomNavigationDrawerItem(
                                item = item,
                                selected = item == selectedNavItem,
                                onItemClick = { selectedNavItem = item }
                            )
                        }

                        Spacer(Modifier.weight(1f))

                        // Cart Button
                        Row(
                            modifier = Modifier
                                .padding(horizontal = 20.dp)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primary)
                                .padding(vertical = 12.dp)
                                .clickable(enabled = true, onClick = onViewCartClick),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.ShoppingCart,
                                contentDescription = "View Cart",
                                tint = Color.White
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "View Cart (${cartItems.size})",
                                color = Color.White,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }

                // Main Content Area
                Box(modifier = Modifier.fillMaxSize()) {
                    val displayedItems = when {
                        searchQuery.isNotEmpty() -> MenuItems.items.filter {
                            it.name.contains(searchQuery, ignoreCase = true) ||
                                    it.description.contains(searchQuery, ignoreCase = true)
                        }
                        selectedNavItem.id == "for_you" -> MenuItems.getTrendingItems()
                        else -> MenuItems.getItemsByCategory(selectedNavItem.id)
                    }

                    MenuContent(
                        selectedNavItem = selectedNavItem,
                        items = displayedItems,
                        onItemClick = { item ->
                            cartItems = cartItems + item
                            cartState.addItem(
                                id = item.id,
                                name = item.name,
                                price = item.price
                            )

                            snackbarManager.showMessage("Added 1 ${item.name}")
                        }
                    )
                }
            }
        }
    }
} 