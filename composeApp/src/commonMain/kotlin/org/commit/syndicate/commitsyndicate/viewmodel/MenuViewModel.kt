package org.commit.syndicate.commitsyndicate.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.commit.syndicate.commitsyndicate.model.MenuItem
import org.commit.syndicate.commitsyndicate.network.MenuApiFactory

class MenuViewModel : ViewModel() {
    private val menuApi = MenuApiFactory.createMenuApi()
    
    private val _menuItems = MutableStateFlow<List<MenuItem>>(emptyList())
    val menuItems: StateFlow<List<MenuItem>> = _menuItems.asStateFlow()
    
    private val _selectedCategory = MutableStateFlow<String?>(null)
    val selectedCategory: StateFlow<String?> = _selectedCategory.asStateFlow()
    
    private val _categories = MutableStateFlow<List<String>>(emptyList())
    val categories: StateFlow<List<String>> = _categories.asStateFlow()
    
    init {
        loadMenuItems()
    }
    
    private fun loadMenuItems() {
        viewModelScope.launch {
            try {
                val items = menuApi.getMenuItems()
                _menuItems.value = items
                _categories.value = items.map { it.category }.distinct().sorted()
                if (_selectedCategory.value == null && _categories.value.isNotEmpty()) {
                    _selectedCategory.value = _categories.value.first()
                }
            } catch (e: Exception) {
                // Handle error - you might want to add error state handling here
                println("Error loading menu items: ${e.message}")
            }
        }
    }
    
    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }
    
    fun getMenuItemsForCategory(category: String): List<MenuItem> {
        return _menuItems.value.filter { it.category == category }
    }
} 