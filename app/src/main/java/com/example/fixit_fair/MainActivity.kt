package com.example.fixit_fair

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var btnUser: Button
    private lateinit var btnProvider: Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Handle system UI insets (optional, safe padding)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Initialize buttons
        btnUser = findViewById(R.id.btnUser)
        btnProvider = findViewById(R.id.btnProvider)
        // Handle "Continue as User"
        btnUser.setOnClickListener {
            Toast.makeText(this, "Continuing as User", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, UserLoginActivity::class.java)
            startActivity(intent)
        }

        // Handle "Continue as Provider"
        btnProvider.setOnClickListener {
            Toast.makeText(this, "Continuing as Provider", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ProviderLoginActivity::class.java)
            startActivity(intent)
        }
    }
}
