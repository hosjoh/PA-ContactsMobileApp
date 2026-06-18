package com.example.pacontactsmobileapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

// Hosea Johnson
// PA - Contacts Mobile App
// 6/18/2026
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val ameliaButton = findViewById<Button>(R.id.btnAmeliaDetails)
        val aaronButton = findViewById<Button>(R.id.btnAaronDetails)

        ameliaButton.setOnClickListener {
            startActivity(Intent(this, AmeliaAdamsActivity::class.java))
        }

        aaronButton.setOnClickListener {
            startActivity(Intent(this, AaronAndersonActivity::class.java))
        }
    }
}