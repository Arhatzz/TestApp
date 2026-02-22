package com.example.test

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Prodgeas : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_prodgeas)
        val btnmap = findViewById<Button>(R.id.btnmap)
        val btnBack = findViewById<View>(R.id.btnBack)
        btnmap.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://maps.app.goo.gl/3Dhct2HtjMxRgeWa6")
            )
            startActivity(intent)
        }
        btnBack?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
        }
    }