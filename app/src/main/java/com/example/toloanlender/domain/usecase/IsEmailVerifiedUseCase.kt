package com.example.toloanlender.domain.usecase

import com.example.toloanlender.domain.repository.AuthRepository
import javax.inject.Inject

class IsEmailVerifiedUseCase @Inject constructor(
    private val authRepository: AuthRepository
){

    operator fun invoke(): Boolean = authRepository.isEmailVerified()

}