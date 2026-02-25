package com.example.madlab_assign05

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tempInput = findViewById<EditText>(R.id.etTemperature)
        val btnCtoF = findViewById<Button>(R.id.btnCtoF)
        val btnFtoC = findViewById<Button>(R.id.btnFtoC)
        val result = findViewById<TextView>(R.id.tvResult)

        btnCtoF.setOnClickListener {
            val value = tempInput.text.toString()

            if (value.isEmpty()) {
                Toast.makeText(this, "Please enter temperature", Toast.LENGTH_SHORT).show()
            } else {
                val celsius = value.toDouble()
                val fahrenheit = (celsius * 9/5) + 32
                result.text = "Fahrenheit: $fahrenheit °F"
            }
        }

        btnFtoC.setOnClickListener {
            val value = tempInput.text.toString()

            if (value.isEmpty()) {
                Toast.makeText(this, "Please enter temperature", Toast.LENGTH_SHORT).show()
            } else {
                val fahrenheit = value.toDouble()
                val celsius = (fahrenheit - 32) * 5/9
                result.text = "Celsius: $celsius °C"
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}