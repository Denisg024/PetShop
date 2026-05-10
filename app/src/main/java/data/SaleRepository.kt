package com.example.petshop.data

import com.example.petshop.models.Sale

object SaleRepository {

    private val sales = mutableListOf<Sale>()

    fun getAll() = sales

    fun add(s: Sale) {
        sales.add(s)
    }
}