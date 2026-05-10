package com.example.petshop

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.adapters.ProductAdapter
import com.example.petshop.models.Product
import com.example.petshop.utils.CartManager

class CartActivity : AppCompatActivity() {

    private lateinit var recyclerCart: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var txtTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_cart)

        recyclerCart =
            findViewById(R.id.recyclerCart)

        txtTotal =
            findViewById(R.id.txtTotal)

        recyclerCart.layoutManager =
            LinearLayoutManager(this)

        // Lista mutable
        val cartProducts: MutableList<Product> =
            CartManager.getProducts().toMutableList()

        // Actualizar total
        fun actualizarTotal() {

            var total = 0

            for (producto in cartProducts) {

                val precioLimpio = producto.precio
                    .replace("$", "")
                    .replace(".", "")
                    .replace(",", "")
                    .trim()

                total += precioLimpio.toInt()
            }

            txtTotal.text = "Total: $${total}"
        }

        // Adapter
        adapter = ProductAdapter(

            cartProducts,

            onEdit = { },

            onDelete = { product ->

                cartProducts.remove(product)

                adapter.notifyDataSetChanged()

                actualizarTotal()

                Toast.makeText(
                    this,
                    "Producto eliminado del carrito",
                    Toast.LENGTH_SHORT
                ).show()
            },

            isSeller = false
        )

        recyclerCart.adapter = adapter

        actualizarTotal()
    }
}