package com.example.cuumentalfitnesshealthapp

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ConfirmationScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_confirmation_screen)

        val nameTextView = findViewById<TextView>(R.id.nameTextView)
        val ageTextView = findViewById<TextView>(R.id.ageTextView)
        val programmeTextView = findViewById<TextView>(R.id.programmeTextView)

        // --- START OF FIX ---

        // 1. Get the Parcelable "Members" object from the intent.
        // This is the modern, safe way to get a custom object.
        val memberData = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("MEMBER_DATA", Members::class.java)
        } else {
            // This is the older, deprecated way for older Android versions.
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<Members>("MEMBER_DATA")
        }

        // 2. Check if the data is not null and then update the TextViews.
        // The 'let' block only runs if memberData is successfully retrieved.
        memberData?.let {
            nameTextView.text = "Name: ${it.userName}"
            ageTextView.text = "Age: ${it.userAge}"
            programmeTextView.text = "Programme: ${it.userProgramme}"
        }

        // --- END OF FIX ---


    }
}