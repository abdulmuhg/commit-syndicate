package org.commit.syndicate.commitsyndicate.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.commit.syndicate.commitsyndicate.model.MenuItem
import org.commit.syndicate.commitsyndicate.model.NavigationItem

@Composable
fun MenuContent(
    selectedNavItem: NavigationItem,
    items: List<MenuItem>,
    onItemClick: (MenuItem) -> Unit = {}
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        // Header
        Text(
            selectedNavItem.title,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(Modifier.height(24.dp))
        
        // Grid of items
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 320.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(items) { item ->
                MenuItemCard(
                    item = item,
                    onItemClick = { onItemClick(item) }
                )
            }
        }
    }
} 