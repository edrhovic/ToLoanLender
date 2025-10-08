package com.example.toloanlender.data.dto

data class RegisterData (
    val email: String = "",
    val role: String = "lender",
    val firstName: String = "",
    val middleName: String? = "",
    val lastName: String = "",
    val birthDate: String = "",
    val age: String = "",
    val address: String = "",
    val contactNumber: String = "",
    val frontId: String = "",
    val backId: String = "",
    val idType: String = "",
    val permitUrl: String? = "",
    val status: String = "pending"
)