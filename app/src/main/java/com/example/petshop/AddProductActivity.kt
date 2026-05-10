package com.example.petshop.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.R
import com.example.petshop.models.Product

class AddProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_add_product)

        val txtName = findViewById<EditText>(R.id.txtName)
        val txtPrice = findViewById<EditText>(R.id.txtPrice)
        val txtStock = findViewById<EditText>(R.id.txtStock)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {

            val product = Product(
                1,
                txtName.text.toString(),
                txtPrice.text.toString().toDouble(),
                txtStock.text.toString().toInt()
            )

            Toast.makeText(
                this,
                "Producto guardado: ${product.name}",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}