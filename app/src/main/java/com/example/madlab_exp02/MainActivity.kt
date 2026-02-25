package com.example.madlab_exp02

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

        val etFirstNumber : EditText = findViewById(R.id.etFirstNumber)
        val etSecondNumber : EditText = findViewById(R.id.etSecondNumber)
        val btAdd : Button = findViewById(R.id.btAdd)
        val btSubtract : Button = findViewById(R.id.btSubtract)
        val btMultiply : Button = findViewById(R.id.btMultiply)
        val btDivide : Button = findViewById(R.id.btDivide)
        val tvResult : TextView = findViewById(R.id.tvResult)

        fun getNumbers(): Pair<Double, Double>?{
            val num1=etFirstNumber.text.toString()
            val num2=etSecondNumber.text.toString()
            if(num1.isEmpty()||num2.isEmpty()){
                Toast.makeText(this, "Enter both the Numbers !",Toast.LENGTH_SHORT).show()
            }
            return Pair(num1.toDouble(), num2.toDouble())
        }
        btAdd.setOnClickListener {
            val numbers = getNumbers()
            if(numbers != null){
                tvResult.text="Result: ${numbers.first + numbers.second}"
            }
        }
        btSubtract.setOnClickListener {
            val numbers = getNumbers()
            if(numbers != null){
                tvResult.text="Result: ${numbers.first - numbers.second}"
            }
        }
        btMultiply.setOnClickListener {
            val numbers = getNumbers()
            if(numbers != null){
                tvResult.text="Result: ${numbers.first * numbers.second}"
            }
        }
        btDivide.setOnClickListener {
            val numbers = getNumbers()
            if(numbers != null){
                if(numbers.second==0.0){
                    Toast.makeText(this,"Can't divide by zero",Toast.LENGTH_SHORT).show()
                }else{
                    tvResult.text="Result: ${numbers.first / numbers.second}"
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