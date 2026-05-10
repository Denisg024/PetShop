package com.example.petshop.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.R
import com.example.petshop.adapters.UserAdapter
import com.example.petshop.data.UserRepository

class UserActivity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_users)

        val recycler = findViewById<RecyclerView>(R.id.recyclerUsers)
        recycler.layoutManager = LinearLayoutManager(this)

        adapter = UserAdapter(
            UserRepository.getAll(),
            onDelete = { id ->
                UserRepository.delete(id)
                refresh()
            },
            onEdit = { }
        )

        recycler.adapter = adapter
    }

    private fun refresh() {
        adapter.updateList(UserRepository.getAll())
    }
}