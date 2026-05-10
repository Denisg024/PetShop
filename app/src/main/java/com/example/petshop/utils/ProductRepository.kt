package com.example.petshop.utils

import com.example.petshop.models.Product

object ProductRepository {

    private val productList = mutableListOf(

        Product(
            1,
            "Concentrado Premium",
            80000.0,
            10
        ),

        Product(
            2,
            "Juguete para perro",
            25000.0,
            15
        ),

        Product(
            3,
            "Cama para gato",
            120000.0,
            5
        )
    )

    fun getProducts(): MutableList<Product> {

        return productList
    }

    fun addProduct(product: Product) {

        productList.add(product)
    }

    fun deleteProduct(product: Product) {

        productList.remove(product)
    }

    fun updateProduct(
        oldProduct: Product,
        newProduct: Product
    ) {

        val index = productList.indexOf(oldProduct)

        if(index != -1){

            productList[index] = newProduct
        }
    }
}