package com.example.petshop.data

import com.example.petshop.models.Product

object ProductRepository {

    private val products = mutableListOf(

        Product(
            1,
            "Dog Chow",
            20000.0,
            10
        ),

        Product(
            2,
            "Whiskas",
            15000.0,
            5
        ),

        Product(
            3,
            "Pelota",
            12000.0,
            8
        )
    )

    fun getAll(): MutableList<Product> {
        return products
    }

    fun add(product: Product) {
        products.add(product)
    }

    fun delete(id: Int) {
        products.removeIf { it.id == id }
    }

    fun update(product: Product) {

        val index = products.indexOfFirst {
            it.id == product.id
        }

        if (index != -1) {
            products[index] = product
        }
    }
}