package com.example.madlab_assign04

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etMin : EditText = findViewById(R.id.etMin)
        val etMax : EditText = findViewById(R.id.etMax)
        val btGenerate : Button = findViewById(R.id.btGenerate)
        val tvDisplay : TextView = findViewById(R.id.tvDisplay)

        btGenerate.setOnClickListener {
            val MinStr = etMin.toString().trim()
            val MaxStr = etMax.toString().trim()
            if(MinStr.isEmpty() || MaxStr.isEmpty()) {
                Toast.makeText(this, "Enter minimum and maximum range !!", Toast.LENGTH_SHORT).show()

            }else{
                val Min = MinStr.toInt()
                val Max = MaxStr.toInt()
                if(Min>Max){
                    Toast.makeText(this,"Maximum range value cannot be smaller",Toast.LENGTH_SHORT).show()
                }else{
                    val randomNumber = Random.nextInt(Min, Max + 1)
                    tvDisplay.text = "Random Number: $randomNumber"
                }
            }
        }





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}