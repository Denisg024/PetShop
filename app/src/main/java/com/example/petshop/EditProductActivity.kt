package com.example.petshop

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProductActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_edit_product)

        etName = findViewById(R.id.etName)
        etPrice = findViewById(R.id.etPrice)
        btnSave = findViewById(R.id.btnSave)

        // Recibir datos
        val nombre = intent.getStringExtra("nombre")
        val precio = intent.getStringExtra("precio")

        // Mostrar datos
        etName.setText(nombre)
        etPrice.setText(precio)

        // Guardar cambios
        btnSave.setOnClickListener {

            Toast.makeText(
                this,
                "Producto actualizado",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }
}