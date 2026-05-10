package com.example.petshop.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.R
import com.example.petshop.adapters.ProductAdapter
import com.example.petshop.models.Product

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerCart: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cart)

        recyclerCart = findViewById(R.id.recyclerCart)

        recyclerCart.layoutManager = LinearLayoutManager(this)

        val cartProducts = mutableListOf(
            Product(1, "Dog Chow", 20000.0, 2),
            Product(2, "Whiskas", 15000.0, 1)
        )

        adapter = ProductAdapter(cartProducts)

        recyclerCart.adapter = adapter
    }
}