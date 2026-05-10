package com.example.petshop

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.utils.UserSession
import com.example.petshop.activities.AdminActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val spinner =
            findViewById<Spinner>(R.id.spRol)

        val btnIngresar =
            findViewById<Button>(R.id.btnIngresar)

        val roles = arrayOf(
            "Administrador",
            "Vendedor",
            "Comprador"
        )

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            roles
        )

        btnIngresar.setOnClickListener {

            val rolSeleccionado =
                spinner.selectedItem.toString()

            // 🔥 Guardar sesión del usuario
            UserSession.userName = "Usuario Demo"
            UserSession.userRole = rolSeleccionado

            when (rolSeleccionado) {

                "Administrador" -> {

                    startActivity(
                        Intent(this, AdminActivity::class.java)
                    )
                }

                "Vendedor" -> {

                    startActivity(
                        Intent(this, SellerActivity::class.java)
                    )
                }

                "Comprador" -> {

                    startActivity(
                        Intent(this, BuyerActivity::class.java)
                    )
                }
            }

            finish()
        }
    }
}