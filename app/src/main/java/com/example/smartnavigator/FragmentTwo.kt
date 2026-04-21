package com.example.smartnavigator

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class FragmentTwo : Fragment(R.layout.fragment_two) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvWelcome = view.findViewById<TextView>(R.id.tvWelcome)
        val btnCrazy = view.findViewById<Button>(R.id.btnCrazy)
        
        val username = arguments?.getString("username") ?: "Mysterious User"

        tvWelcome.text = "Welcome, $username! ✨"
        
        // Let's get crazy - Launching the Second Activity!
        btnCrazy.setOnClickListener {
            val intent = Intent(requireContext(), SecondActivity::class.java)
            intent.putExtra("USERNAME", username)
            startActivity(intent)
        }
    }
}