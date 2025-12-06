package com.example.automart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class profile : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        findViewById<ImageView>(R.id.arrow3).setOnClickListener {
            startActivity(Intent(this, home::class.java))
        }

        // Edit profile button (correct type)
        findViewById<Button>(R.id.btnEditProfile).setOnClickListener {

            startActivity(Intent(this, edit_profile::class.java))
        }

        // Logout
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            startActivity(Intent(this, login::class.java))
            finishAffinity()
        }


    }
}