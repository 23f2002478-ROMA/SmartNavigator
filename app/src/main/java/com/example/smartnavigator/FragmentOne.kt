package com.example.smartnavigator

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment

class FragmentOne : Fragment(R.layout.fragment_one) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.etName)
        val btn = view.findViewById<Button>(R.id.btnNextFragment)

        btn.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("username", etName.text.toString())

            val fragmentTwo = FragmentTwo()
            fragmentTwo.arguments = bundle

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragmentTwo)
                .addToBackStack(null)
                .commit()
        }
    }
}