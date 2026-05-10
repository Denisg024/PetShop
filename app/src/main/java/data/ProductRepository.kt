package com.example.petshop.data

import com.example.petshop.models.Product

object ProductRepository {

    private val products = mutableListOf<Product>()

    fun getAll() = products

    fun add(p: Product) {
        products.add(p)
    }

    fun delete(id: Int) {
        products.removeIf { it.id == id }
    }

    fun update(p: Product) {
        val index = products.indexOfFirst { it.id == p.id }
        if (index != -1) products[index] = p
    }
}