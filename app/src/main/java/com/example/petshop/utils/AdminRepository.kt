package com.example.petshop.utils

import com.example.petshop.models.Order
import com.example.petshop.models.Product
import com.example.petshop.models.User

object AdminRepository {

    val users = mutableListOf<User>()
    val orders = mutableListOf<Order>()
    val products = ProductRepository.getProducts()

    fun addUser(user: User) {
        users.add(user)
    }

    fun deleteUser(user: User) {
        users.remove(user)
    }

    fun addOrder(order: Order) {
        orders.add(order)
    }

    fun approveOrder(order: Order) {
        order.status = "APPROVED"
    }

    fun rejectOrder(order: Order) {
        order.status = "REJECTED"
    }

    fun getTotalProducts() = products.size

    fun getTotalUsers() = users.size

    fun getPendingOrders() =
        orders.count { it.status == "PENDING" }

    fun getApprovedOrders() =
        orders.count { it.status == "APPROVED" }
}