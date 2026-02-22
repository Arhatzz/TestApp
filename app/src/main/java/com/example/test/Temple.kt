package com.example.test

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Temple : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_temple)
        val card1 = findViewById<CardView>(R.id.card1)
        val card2 = findViewById<CardView>(R.id.card2)
        val card3 = findViewById<CardView>(R.id.card3)
        val card4 = findViewById<CardView>(R.id.card4)
        val card5 = findViewById<CardView>(R.id.card5)
        val btnBack = findViewById<View>(R.id.btnBack)
        card1.setOnClickListener {
            val intent = Intent(this, Prodgeas::class.java)
            startActivity(intent)
        }
        card2.setOnClickListener {
            val intent = Intent(this, BangChak::class.java)
            startActivity(intent)
        }
        card3.setOnClickListener {
            val intent = Intent(this, Intharam::class.java)
            startActivity(intent)
        }
        card4.setOnClickListener {
            val intent = Intent(this, ThongKhung::class.java)
            startActivity(intent)
        }
        card5.setOnClickListener {
            val intent = Intent(this, PakKlongPhraUdom::class.java)
            startActivity(intent)
        }
        btnBack?.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }
    }
}