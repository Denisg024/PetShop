package com.example.petshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.petshop.adapters.ProductAdapter
import com.example.petshop.models.Product

class SellerActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter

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

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_seller)

        // Botón agregar
        val agregar =
            findViewById<Button>(R.id.btnAgregarProducto)

        agregar.setOnClickListener {

            startActivity(
                Intent(this, AddProductActivity::class.java)
            )
        }

        // RecyclerView
        recyclerView =
            findViewById(R.id.recyclerProducts)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        // Adapter
        adapter = ProductAdapter(

            productList,

            onEdit = { product ->

                val intent =
                    Intent(this, EditProductActivity::class.java)

                intent.putExtra("nombre", product.nombre)
                intent.putExtra("precio", product.precio)
                intent.putExtra("imagen", product.imagen)

                startActivity(intent)
            },

            onDelete = { product ->

                productList.remove(product)

                adapter.notifyDataSetChanged()

                Toast.makeText(
                    this,
                    "Producto eliminado",
                    Toast.LENGTH_SHORT
                ).show()
            },

            isSeller = true
        )

        recyclerView.adapter = adapter
    }
}