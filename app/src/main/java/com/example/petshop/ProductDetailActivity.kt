package com.example.petshop.activities

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.petshop.R
import com.example.petshop.models.Product

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_product_detail)

        val txtDetail = findViewById<TextView>(R.id.txtDetail)

        val product = Product(
            1,
            "Dog Chow",
            20000.0,
            10
        )

        txtDetail.text =
            "${product.name}\nPrecio: ${product.price}\nStock: ${product.stock}"
    }
}