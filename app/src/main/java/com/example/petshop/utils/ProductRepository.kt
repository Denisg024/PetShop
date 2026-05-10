package com.example.petshop.utils

import com.example.petshop.R
import com.example.petshop.models.Product

object ProductRepository {

    private val productList = mutableListOf(

        Product(
            "Concentrado Premium",
            "$80.000",
            R.drawable.ic_pet
        ),

        Product(
            "Juguete para perro",
            "$25.000",
            R.drawable.ic_pet
        ),

        Product(
            "Cama para gato",
            "$120.000",
            R.drawable.ic_pet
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