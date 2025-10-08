package com.example.toloanlender.domain.usecase

import com.example.toloanlender.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    suspend operator fun invoke(): Result<Unit> = authRepository.logout()


}