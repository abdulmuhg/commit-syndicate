package org.commit.syndicate.commitsyndicate.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import org.commit.syndicate.commitsyndicate.component.CustomNavigationDrawerItem
import org.commit.syndicate.commitsyndicate.ui.components.MenuItemCard
import org.commit.syndicate.commitsyndicate.viewmodel.MenuViewModel
import org.commit.syndicate.commitsyndicate.state.CartState
import org.commit.syndicate.commitsyndicate.state.SnackbarManager
import org.commit.syndicate.commitsyndicate.ui.theme.MainTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MenuViewModel,
    cartState: CartState,
    onViewCartClick: () -> Unit = {},
    snackbarManager: SnackbarManager
) {
    val categories by viewModel.categories.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    val menuItems by viewModel.menuItems.collectAsState()

    MainTheme {
        PermanentNavigationDrawer(
            drawerContent = {
                PermanentDrawerSheet(Modifier.width(240.dp).padding(bottom = 16.dp)) {
                    Spacer(Modifier.height(12.dp))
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
                    Spacer(Modifier.height(8.dp))
                    categories.forEach { category ->
                        CustomNavigationDrawerItem(
                            item = category,
                            selected = category == selectedCategory,
                            onItemClick = { viewModel.selectCategory(category) },
                        )
                    }
                    Spacer(Modifier.weight(1f))

                    Row(
                        modifier = Modifier
                            .padding(horizontal = 20.dp)
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(enabled = true, onClick = onViewCartClick)
                            .background(MaterialTheme.colorScheme.primary)
                            .padding(vertical = 12.dp),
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
                            "View Cart (${cartState.totalItems})",
                            color = Color.White,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        ) {
            selectedCategory?.let { category ->
                val categoryItems = viewModel.getMenuItemsForCategory(category)

                Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(24.dp))

                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 240.dp),
                        contentPadding = PaddingValues(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(categoryItems) { menuItem ->
                            MenuItemCard(
                                name = menuItem.dish_name,
                                description = menuItem.description,
                                price = menuItem.price,
                                imageUrl = menuItem.image_url,
                                onAddToCart = {
                                    cartState.addItem(menuItem.dish_name, menuItem.price)
                                    snackbarManager.showMessage("Added 1 ${menuItem.dish_name}")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
} 