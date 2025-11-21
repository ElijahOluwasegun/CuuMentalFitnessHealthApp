package com.example.cuumentalfitnesshealthapp

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Members(
    val userName: String,
    val userAge: String,
    val userProgramme: String
) : Parcelable
