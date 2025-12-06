package com.example.automart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class car_details : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_car_details)


        findViewById<ImageView>(R.id.arrow02).setOnClickListener {
            startActivity(Intent(this,home::class.java))
        }
        findViewById<Button>(R.id.btnAddToCart).setOnClickListener{
            Toast.makeText(this,"Added to cart",Toast.LENGTH_SHORT).show()
        }


    }
}