package com.example.toloanlender.domain.usecase

import android.content.Context
import com.example.toloanlender.domain.models.RegisterDataInput
import com.example.toloanlender.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyRegistrationUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(registerData: RegisterDataInput, context: Context): Result<Unit> {
        return authRepository.verifyRegistration(registerData, context)
    }

}