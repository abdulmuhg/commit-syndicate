package org.commit.syndicate.commitsyndicate.model

data class NavigationItem(
    val id: String,
    val title: String,
    val icon: String,
    val isSelected: Boolean = false
)

object NavigationItems {
    val items = listOf(
        NavigationItem("for_you", "For You", "icons/for_you.png"),
        NavigationItem("special_combo", "Special Combo", "icons/special_combo.png"),
        NavigationItem("breakfast", "Breakfast", "icons/breakfast_yiros.png"),
        NavigationItem("fries", "Fries", "icons/fries.png"),
        NavigationItem("drinks", "Drinks", "icons/drinks.png"),
        NavigationItem("snacks", "Snacks", "icons/snacks.png"),
        NavigationItem("dessert", "Dessert", "icons/dessert.png")
    )
} 