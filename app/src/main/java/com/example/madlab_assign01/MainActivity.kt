package com.example.madlab_assign01

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import android.widget.Toast
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val email: EditText  = findViewById(R.id.etEmail)
        val password : EditText = findViewById(R.id.etPassword)
        val validateBtn : Button = findViewById(R.id.btnValidate)

        validateBtn.setOnClickListener {

            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString().trim()

            // i) Check empty fields
            if (emailText.isEmpty() || passwordText.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ii) Validate college email (example: must end with @college.edu)
            val collegeEmailPattern = Regex("^[A-Za-z0-9._%+-]+@college\\.edu$")

            if (!collegeEmailPattern.matches(emailText)) {
                Toast.makeText(this, "Enter valid college email ID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // iii) Password validation
            val passwordPattern = Regex(
                "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#\$%^&+=!]).{12,}$"
            )

            if (!passwordPattern.matches(passwordText)) {
                Toast.makeText(this,
                    "Password must be 12+ chars with 1 uppercase, 1 number & 1 special symbol",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Validation Successful ✅", Toast.LENGTH_SHORT).show()
        }




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}