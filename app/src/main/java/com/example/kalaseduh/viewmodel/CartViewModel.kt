package com.example.kalaseduh.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.kalaseduh.data.CartItem

class CartViewModel: ViewModel() {
    var cartItems = mutableStateListOf<CartItem>()
        private set

    val totalItems: Int
        get() = cartItems.sumOf { it.quantity }

    val totalPrice: Int
        get() = cartItems.sumOf { it.totalPrice }

    fun addToCart(newItem: CartItem) {
        val index = cartItems.indexOfFirst {
            it.product.id == newItem.product.id &&
                    it.temperature == newItem.temperature &&
                    it.size == newItem.size &&
                    it.milkOption == newItem.milkOption &&
                    it.sweetLevel == newItem.sweetLevel &&
                    it.note == newItem.note
        }

        if (index != -1) {
            val existing = cartItems[index]
            cartItems[index] = existing.copy(quantity = existing.quantity + newItem.quantity)
        } else {
            cartItems.add(newItem)
        }
    }

    fun increase(item: CartItem) {
        val index = cartItems.indexOf(item)
        if (index != -1) cartItems[index] = item.copy(quantity = item.quantity + 1)
    }

    fun decrease(item: CartItem) {
        val index = cartItems.indexOf(item)
        if (index != -1) {
            if (item.quantity > 1) {
                cartItems[index] = item.copy(quantity = item.quantity - 1)
            } else {
                cartItems.removeAt(index)
            }
        }
    }

    fun clearCart() {
        cartItems.clear()
    }
}