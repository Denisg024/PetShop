package com.example.petshop.data

import com.example.petshop.models.User

object UserRepository {

    private val users = mutableListOf<User>()

    fun getAll() = users

    fun add(user: User) {
        users.add(user)
    }

    fun delete(id: Int) {
        users.removeIf { it.id == id }
    }

    fun update(user: User) {
        val index = users.indexOfFirst { it.id == user.id }
        if (index != -1) users[index] = user
    }
}