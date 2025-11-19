package com.example.mad_assignment

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    // Using lateinit for variable initialization in onCreate
    private lateinit var imagesCard: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Initialization using findViewById
        imagesCard = findViewById(R.id.imageCard)

        // 2. Setting the Click Listener using a concise lambda expression
        imagesCard.setOnClickListener {
            val intent = Intent(this, ImageActivity::class.java)
            startActivity(intent)
        }
    }
}