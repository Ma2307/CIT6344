package com.example.tut2_maimanamohammadazeem

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.View
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.btnConvert)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)

            insets
        }
    }

    fun convertValue(view: View) {

        val milesInput = findViewById<EditText>(R.id.editMiles)

        val resultText = findViewById<TextView>(R.id.txtResult)

        val input = milesInput.text.toString()

        if (input.isNotEmpty()) {
            val miles = input.toDouble()
            val kilometres = miles * 1.60934

            resultText.text =
                "$miles Miles = %.2f KM".format(kilometres)

        } else {
            resultText.text = "Please enter a value."
        }
    }

}
