package org.commit.syndicate.commitsyndicate.model

data class MenuItem(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val categoryId: String,
    val isTrending: Boolean = false
)

object MenuItems {
    val items = listOf(
        // Breakfast Combos
        MenuItem(
            id = "breakfast_combo_1",
            name = "Breakfast Combo",
            description = "Delicious breakfast served with fries and a drink",
            price = 68.50,
            imageUrl = "images/breakfast_combo.jpg",
            categoryId = "breakfast",
            isTrending = true
        ),
        MenuItem(
            id = "special_combo_1",
            name = "Special Combo ",
            description = "Our signature  combo with extra toppings",
            price = 72.00,
            imageUrl = "images/special_combo.jpg",
            categoryId = "special_combo"
        ),
        
        // Fries
        MenuItem(
            id = "fries_1",
            name = "Classic Fries",
            description = "Crispy golden fries seasoned with our special salt blend",
            price = 12.50,
            imageUrl = "images/classic_fries.jpg",
            categoryId = "fries",
            isTrending = true
        ),
        MenuItem(
            id = "fries_2",
            name = "Loaded Fries",
            description = "Topped with melted cheese, bacon bits, and special sauce",
            price = 18.50,
            imageUrl = "images/loaded_fries.jpg",
            categoryId = "fries"
        ),
        MenuItem(
            id = "fries_3",
            name = "Sweet Potato Fries",
            description = "Sweet and crispy fries served with aioli",
            price = 14.50,
            imageUrl = "images/sweet_potato_fries.jpg",
            categoryId = "fries"
        ),
        
        // Drinks
        MenuItem(
            id = "drink_1",
            name = "Fresh Lemonade",
            description = "Homemade lemonade with fresh mint leaves",
            price = 8.50,
            imageUrl = "images/lemonade.jpg",
            categoryId = "drinks"
        ),
        MenuItem(
            id = "drink_2",
            name = "Iced Coffee",
            description = "Premium cold brew coffee with milk",
            price = 9.50,
            imageUrl = "images/iced_coffee.jpg",
            categoryId = "drinks",
            isTrending = true
        ),
        MenuItem(
            id = "drink_3",
            name = "Soft Drinks",
            description = "Various soft drinks available (600ml)",
            price = 6.50,
            imageUrl = "images/soft_drinks.jpg",
            categoryId = "drinks"
        ),
        
        // Snacks
        MenuItem(
            id = "snack_1",
            name = "Halloumi Fries",
            description = "Crispy fried halloumi sticks with dipping sauce",
            price = 16.50,
            imageUrl = "images/halloumi_fries.jpg",
            categoryId = "snacks",
            isTrending = true
        ),
        MenuItem(
            id = "snack_2",
            name = "Chicken Wings",
            description = "Spicy buffalo wings with blue cheese dip (6pcs)",
            price = 18.50,
            imageUrl = "images/chicken_wings.jpg",
            categoryId = "snacks"
        ),
        MenuItem(
            id = "snack_3",
            name = "Onion Rings",
            description = "Beer-battered onion rings with ranch sauce",
            price = 14.50,
            imageUrl = "images/onion_rings.jpg",
            categoryId = "snacks"
        ),
        
        // Desserts
        MenuItem(
            id = "dessert_1",
            name = "Baklava",
            description = "Traditional honey-soaked pastry with nuts",
            price = 12.50,
            imageUrl = "images/baklava.jpg",
            categoryId = "dessert",
            isTrending = true
        ),
        MenuItem(
            id = "dessert_2",
            name = "Greek Yogurt",
            description = "Creamy yogurt with honey and walnuts",
            price = 10.50,
            imageUrl = "images/greek_yogurt.jpg",
            categoryId = "dessert"
        ),
        MenuItem(
            id = "dessert_3",
            name = "Chocolate Loukoumades",
            description = "Greek donuts drizzled with chocolate sauce",
            price = 15.50,
            imageUrl = "images/loukoumades.jpg",
            categoryId = "dessert"
        )
    )

    fun getItemsByCategory(categoryId: String): List<MenuItem> {
        return items.filter { it.categoryId == categoryId }
    }

    fun getTrendingItems(): List<MenuItem> {
        return items.filter { it.isTrending }
    }
} 