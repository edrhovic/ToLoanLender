package com.example.toloanlender.presentation.viewmodels

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.toloanlender.domain.models.RegisterDataInput
import com.example.toloanlender.domain.usecase.VerifyRegistrationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import com.example.toloanlender.utils.State
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VerifyRegistrationVM @Inject constructor(
    private val verifyRegistrationUseCase: VerifyRegistrationUseCase
) : ViewModel(){


    private val _verifyRegistrationState = MutableStateFlow<State<Unit>>(State.Idle)
    val verifyRegistrationState: StateFlow<State<Unit>> = _verifyRegistrationState.asStateFlow()

    fun verifyRegistration(registerData: RegisterDataInput, context: Context) {
        viewModelScope.launch {
            _verifyRegistrationState.value = State.Loading
            val result = verifyRegistrationUseCase.invoke(registerData, context)
            if (result.isSuccess) {
                _verifyRegistrationState.value = State.Success(Unit)
            } else {
                _verifyRegistrationState.value = State.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
            }
        }
    }

}