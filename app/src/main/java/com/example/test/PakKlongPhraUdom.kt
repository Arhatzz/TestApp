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

class PakKlongPhraUdom : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_pak_klong_phra_udom)
        val btnmap = findViewById<Button>(R.id.btnmap)
        val btnBack = findViewById<View>(R.id.btnBack)
        btnmap.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://maps.app.goo.gl/KtuYjdfUkqNbaypbA")
            )
            startActivity(intent)
        }
        btnBack?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}