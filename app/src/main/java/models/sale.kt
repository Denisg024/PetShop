package com.example.petshop.models

data class Sale(
    var id: Int,
    var productName: String,
    var quantity: Int,
    var total: Double
)