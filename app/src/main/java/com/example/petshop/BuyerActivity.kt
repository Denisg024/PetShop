package com.example.petshop

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.adapters.ProductAdapter
import com.example.petshop.models.Product
import com.example.petshop.utils.ProductRepository
import com.google.android.material.bottomnavigation.BottomNavigationView

class BuyerActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_buyer)

        // RecyclerView
        recycler = findViewById(R.id.recyclerProductos)

        recycler.layoutManager = LinearLayoutManager(this)

        // Bottom Navigation
        val bottomNav =
            findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Productos
        val productos: MutableList<Product> =
            ProductRepository.getProducts().toMutableList()

        // Adapter
        adapter = ProductAdapter(

            productos,

            onEdit = { },

            onDelete = { product ->

                productos.remove(product)

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this,
                    "Producto eliminado",
                    Toast.LENGTH_SHORT
                ).show()
            },

            isSeller = false
        )

        recycler.adapter = adapter

        // Bottom navigation eventos
        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {

                    Toast.makeText(
                        this,
                        "Inicio",
                        Toast.LENGTH_SHORT
                    ).show()

                    true
                }

                R.id.nav_cart -> {

                    startActivity(
                        Intent(this, CartActivity::class.java)
                    )

                    true
                }

                R.id.nav_profile -> {

                    startActivity(
                        Intent(this, ProfileActivity::class.java)
                    )

                    true
                }

                else -> false
            }
        }
    }
}