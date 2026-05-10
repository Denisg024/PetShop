package com.example.petshop.utils

import com.example.petshop.models.Product

object CartManager {

    val cartItems = mutableListOf<Product>()

    fun addProduct(product: Product) {

        cartItems.add(product)
    }

    fun getProducts(): List<Product> {

        return cartItems
    }

    fun clearCart() {

        cartItems.clear()
    }
}