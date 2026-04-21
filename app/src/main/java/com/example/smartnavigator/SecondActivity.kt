package com.example.smartnavigator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        val btnDial = findViewById<Button>(R.id.btnDial)
        val btnNext = findViewById<Button>(R.id.btnNext)

        val receivedName = intent.getStringExtra("USERNAME")

        tvMessage.text = "Welcome, $receivedName"

        // Implicit Intent (Dialer)
        btnDial.setOnClickListener {
            val dialIntent = Intent(Intent.ACTION_DIAL)
            dialIntent.data = Uri.parse("tel:1234567890")
            startActivity(dialIntent)
        }

        // Navigate to ThirdActivity
        btnNext.setOnClickListener {
            val intent = Intent(this, ThirdActivity::class.java)
            intent.putExtra("secondMessage", "Hello $receivedName 🚀")
            startActivity(intent)
        }
    }
}