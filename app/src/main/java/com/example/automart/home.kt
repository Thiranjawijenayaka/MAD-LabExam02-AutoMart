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

class home : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        findViewById<ImageView>(R.id.btnToCart).setOnClickListener {
            startActivity(Intent(this,cart::class.java))
        }
        findViewById<ImageView>(R.id.btnToProfile2).setOnClickListener {
            startActivity(Intent(this,profile::class.java))
        }

        findViewById<Button>(R.id.btnView3).setOnClickListener {
            startActivity(Intent(this,car_details::class.java))
        }


//        Toast.makeText(this, "Home loaded", Toast.LENGTH_SHORT).show()

    }
}