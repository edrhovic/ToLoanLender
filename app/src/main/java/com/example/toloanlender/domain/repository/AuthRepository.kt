package com.example.toloanlender.domain.repository

import android.content.Context
import com.example.toloanlender.data.dto.RegisterData
import com.example.toloanlender.domain.models.RegisterDataInput
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun registerLender(email: String, password: String): Result<Unit>
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun verifyRegistration(registerData: RegisterDataInput, context: Context): Result<Unit>

    suspend fun resetPassword(email: String): Result<Unit>

    fun getLenderData(): Flow<RegisterData?>
    suspend fun verifyEmail(): Result<Unit>

    fun isEmailVerified(): Boolean
    fun logout(): Result<Unit>


}