package org.commit.syndicate.commitsyndicate.state

import androidx.compose.runtime.mutableStateListOf
import org.commit.syndicate.commitsyndicate.model.CartItem

class CartState {
    private val _items = mutableStateListOf<CartItem>()
    val items: List<CartItem> get() = _items.toList()

    val totalItems: Int get() = _items.sumOf { it.quantity }
    val subtotal: Double get() = _items.sumOf { it.price * it.quantity }
    val tax: Double get() = subtotal * 0.1 // 10% tax
    val total: Double get() = subtotal + tax

    fun addItem(id: String, name: String, price: Double) {
        val existingItem = _items.find { it.id == id }
        if (existingItem != null) {
            val index = _items.indexOf(existingItem)
            _items[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            _items.add(CartItem(id, name, price, 1))
        }
    }

    fun removeItem(id: String) {
        val existingItem = _items.find { it.id == id }
        if (existingItem != null) {
            if (existingItem.quantity > 1) {
                val index = _items.indexOf(existingItem)
                _items[index] = existingItem.copy(quantity = existingItem.quantity - 1)
            } else {
                _items.removeAll { it.id == id }
            }
        }
    }

    fun clear() {
        _items.clear()
    }
} 