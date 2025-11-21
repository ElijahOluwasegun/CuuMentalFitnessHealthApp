package com.example.cuumentalfitnesshealthapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val btnNext = findViewById<Button>(R.id.btnNext)
        val nameEditText = findViewById<EditText>(R.id.nameEditText)
        val ageEditText = findViewById<EditText>(R.id.ageEditText)
        val programmeSpinner = findViewById<Spinner>(R.id.programmeSpinner)

        btnNext.setOnClickListener {
            val memberData = Members(
                userName = nameEditText.text.toString(),
                userAge = ageEditText.text.toString(),
                userProgramme = programmeSpinner.selectedItem.toString()
            )

            val intent = Intent(this, ConfirmationScreen::class.java).apply {
                putExtra("MEMBER_DATA", memberData)
            }

            startActivity(intent)
        }

    }
}