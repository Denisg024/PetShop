package com.example.petshop

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.models.Product
import com.example.petshop.utils.CartManager

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_product_detail)

        val nombre =
            findViewById<TextView>(R.id.txtNombreDetalle)

        val precio =
            findViewById<TextView>(R.id.txtPrecioDetalle)

        val descripcion =
            findViewById<TextView>(R.id.txtDescripcion)

        val imagen =
            findViewById<ImageView>(R.id.imgDetalle)

        val boton =
            findViewById<Button>(R.id.btnComprarDetalle)

        val nombreProducto =
            intent.getStringExtra("nombre") ?: ""

        val precioProducto =
            intent.getStringExtra("precio") ?: ""

        nombre.text = nombreProducto
        precio.text = precioProducto

        descripcion.text =
            "Producto premium para mascotas. Alta calidad y excelente cuidado para tu mascota."

        imagen.setImageResource(R.drawable.ic_pet)

        boton.setOnClickListener {

            val producto = Product(
                nombreProducto,
                precioProducto,
                R.drawable.ic_pet
            )

            CartManager.addProduct(producto)

            Toast.makeText(
                this,
                "Producto agregado al carrito",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}