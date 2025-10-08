package com.example.toloanlender.domain.usecase

import com.example.toloanlender.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val authRepository: AuthRepository
){

    suspend operator fun invoke(email: String, password: String): Result<Unit> {
        return authRepository.registerLender(email, password)
    }

}