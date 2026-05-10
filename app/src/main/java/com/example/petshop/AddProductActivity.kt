package com.example.petshop

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.models.Product
import com.example.petshop.utils.ProductRepository

class AddProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_product)

        val etNombre =
            findViewById<EditText>(R.id.etNombre)

        val etPrecio =
            findViewById<EditText>(R.id.etPrecio)

        val btnGuardar =
            findViewById<Button>(R.id.btnGuardar)

        btnGuardar.setOnClickListener {

            val nombre =
                etNombre.text.toString()

            val precio =
                etPrecio.text.toString()

            if(nombre.isNotEmpty() && precio.isNotEmpty()){

                val nuevoProducto = Product(

                    nombre,
                    "$$precio",
                    R.drawable.ic_pet
                )

                ProductRepository.addProduct(
                    nuevoProducto
                )

                Toast.makeText(
                    this,
                    "Producto agregado",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
            else{

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}