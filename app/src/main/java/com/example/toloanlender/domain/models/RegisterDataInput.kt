package com.example.toloanlender.domain.models

import android.net.Uri

data class RegisterDataInput(
    val role: String = "lender",
    val firstName: String,
    val middleName: String? = null,
    val lastName: String,
    val birthDate: String,
    val gender: String,
    val age: String,
    val address: String,
    val contactNumber: String,
    val frontId: Uri,
    val backId: Uri,
    val status: String? = null,
    val idType: String,
    val permitImage: Uri,
)