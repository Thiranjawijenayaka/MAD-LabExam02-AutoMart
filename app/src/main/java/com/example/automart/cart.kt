package com.example.automart

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class cart : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)
        enableEdgeToEdge()

        findViewById<ImageView>(R.id.arrow1).setOnClickListener {
            startActivity(Intent(this,home::class.java))
        }

        findViewById<ImageView>(R.id.arrow1).setOnClickListener {
            startActivity(Intent(this,home::class.java))
        }

        findViewById<ImageView>(R.id.arrow1).setOnClickListener {
            startActivity(Intent(this,home::class.java))
        }


    }
    }
