package com.example.petshop.models

data class Order(
    val productName: String,
    val userName: String,
    var status: String
)