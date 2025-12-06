package com.example.automart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class edit_profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)
        findViewById<ImageView>(R.id.arrow5).setOnClickListener {
            startActivity(Intent(this,profile::class.java))
        }
        findViewById<Button>(R.id.btnsave).setOnClickListener {
            startActivity(Intent(this,profile::class.java))
        }
    }
}