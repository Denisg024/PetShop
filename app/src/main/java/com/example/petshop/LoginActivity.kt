package com.example.petshop.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.R

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        val btnAdmin = findViewById<Button>(R.id.btnAdmin)
        val btnSeller = findViewById<Button>(R.id.btnSeller)
        val btnBuyer = findViewById<Button>(R.id.btnBuyer)

        btnAdmin.setOnClickListener {

            startActivity(
                Intent(this, AdminActivity::class.java)
            )
        }

        btnSeller.setOnClickListener {

            startActivity(
                Intent(this, SellerActivity::class.java)
            )
        }

        btnBuyer.setOnClickListener {

            startActivity(
                Intent(this, BuyerActivity::class.java)
            )
        }
    }
}