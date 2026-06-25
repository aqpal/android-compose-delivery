package com.example.reviewforandroidapp.ui

import androidx.lifecycle.ViewModel
import com.example.reviewforandroidapp.data.model.MenuItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class SharedDeliveryViewModel : ViewModel() {

    private val _cartQuantities = MutableStateFlow<Map<Int, Int>>(emptyMap())
    val cartQuantities: StateFlow<Map<Int, Int>> = _cartQuantities.asStateFlow()

    fun updateQuantity(menuItem: MenuItem, newQuantity: Int) {
        _cartQuantities.update { currentCart ->
            val updatedCart = currentCart.toMutableMap()
            if (newQuantity > 0) {
                updatedCart[menuItem.id] = newQuantity
            } else {
                updatedCart.remove(menuItem.id)
            }
            updatedCart
        }
    }

    fun clearCart() {
        _cartQuantities.value = emptyMap()
    }

    fun getSelectedCartItems(menuItems: List<MenuItem>): List<Pair<MenuItem, Int>> {
        val currentCart = _cartQuantities.value
        return menuItems
            .filter { currentCart.containsKey(it.id) }
            .map { it to (currentCart[it.id] ?: 0) }
    }
}
