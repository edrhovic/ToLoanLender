package com.example.toloanlender.domain.usecase

import com.example.toloanlender.data.dto.RegisterData
import com.example.toloanlender.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCurrentUserUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {

    operator fun invoke(): Flow<RegisterData?> {
        return authRepository.getLenderData()
    }

}