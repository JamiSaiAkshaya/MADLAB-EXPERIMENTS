package com.example.madlab_assign03

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etWeight : EditText = findViewById(R.id.etWeight)
        val etHeight : EditText = findViewById(R.id.etHeight)
        val btBMI : Button = findViewById(R.id.btBMI)
        val tvDisplay : TextView = findViewById(R.id.tvDisplay)

        btBMI.setOnClickListener {
            val weightStr = etWeight.toString().trim()
            val heightStr = etHeight.toString().trim()
            if(weightStr.isEmpty() || heightStr.isEmpty()){
                Toast.makeText(this,"Enter weight and height", Toast.LENGTH_SHORT).show()
            }else{
                val weight = weightStr.toDouble()
                val height = heightStr.toDouble()
                if(height==0.0){
                    Toast.makeText(this,"Height cannot be zero. Please enter the correct value !!", Toast.LENGTH_SHORT).show()
                }else{
                    val bmi=weight/(height*height)
                    tvDisplay.text="You BMI : %.2f".format(bmi)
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