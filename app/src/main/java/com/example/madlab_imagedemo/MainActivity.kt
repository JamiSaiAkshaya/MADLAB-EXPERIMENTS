package com.example.madlab_imagedemo

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val imgviewLogo : ImageView = findViewById(R.id.imgviewLogo)
        val tbtChange : ToggleButton = findViewById(R.id.tbtChange)

        tbtChange.setOnCheckedChangeListener { _, isChecked ->
            if(isChecked)
                imgviewLogo.setImageResource(R.drawable.off)
            else
                imgviewLogo.setImageResource(R.drawable.on)
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}