package com.example.smartnavigator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val tvData = findViewById<TextView>(R.id.tvReceivedData)
        val btnBrowser = findViewById<Button>(R.id.btnBrowser)

        val message = intent.getStringExtra("secondMessage")
        tvData.text = message

        Toast.makeText(this, "Welcome to Advanced Screen", Toast.LENGTH_SHORT).show()

        btnBrowser.setOnClickListener {
            val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com"))
            startActivity(browserIntent)
        }
    }

    override fun onStart() {
        super.onStart()
        Toast.makeText(this, "onStart Called", Toast.LENGTH_SHORT).show()
    }
}