package com.example.toloanlender.domain.usecase

import com.example.toloanlender.domain.repository.AuthRepository
import javax.inject.Inject

class VerifyEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(): Result<Unit> {
        return authRepository.verifyEmail()
    }

}