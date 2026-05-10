package com.example.petshop

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.utils.UserSession

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val txtUser =
            findViewById<TextView>(R.id.txtUserName)

        val txtRole =
            findViewById<TextView>(R.id.txtRole)

        val btnLogout =
            findViewById<Button>(R.id.btnLogout)

        // 🔥 datos dinámicos
        txtUser.text = UserSession.userName
        txtRole.text = UserSession.userRole

        btnLogout.setOnClickListener {

            val intent =
                Intent(this, LoginActivity::class.java)

            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }
    }
}