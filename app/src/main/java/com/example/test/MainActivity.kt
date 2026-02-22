package com.example.test

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btntoulist = findViewById<View>(R.id.btntoulist)
        val cardmain = findViewById<CardView>(R.id.cardmain)
        btntoulist.setOnClickListener {
                btntoulist.setOnClickListener {
                    val intent = Intent(this, Temple::class.java)
                    startActivity(intent)
                }
            }
        cardmain.setOnClickListener {
            val intent = Intent(this, Temple1::class.java)
            startActivity(intent)
    }
}
}