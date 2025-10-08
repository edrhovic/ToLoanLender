package com.example.toloanlender.presentation.viewmodels

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.toloanlender.data.dto.RegisterData
import com.example.toloanlender.domain.usecase.GetCurrentUserUseCase
import com.example.toloanlender.domain.usecase.IsEmailVerifiedUseCase
import com.example.toloanlender.domain.usecase.LoginUseCase
import com.example.toloanlender.domain.usecase.LogoutUseCase
import com.example.toloanlender.domain.usecase.RegisterUseCase
import com.example.toloanlender.domain.usecase.ResetPasswordUseCase
import com.example.toloanlender.domain.usecase.VerifyEmailUseCase
import com.example.toloanlender.utils.State
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val registerUseCase: RegisterUseCase,
    private val loginUseCase: LoginUseCase,
    private val logoutUseCase: LogoutUseCase,
    private val isEmailVerifiedUseCase: IsEmailVerifiedUseCase,
    private val verifyEmailUseCase: VerifyEmailUseCase,
    private val getCurrentUserUseCase: GetCurrentUserUseCase,
    private val resetPasswordUseCase: ResetPasswordUseCase,
) : ViewModel() {

    private val _currentUser = MutableStateFlow<State<RegisterData>>(State.Idle)
    val currentUser: StateFlow<State<RegisterData>> = _currentUser.asStateFlow()

    private val _isAuthenticated = MutableStateFlow<State<Boolean>>(State.Loading)
    val isAuthenticated: StateFlow<State<Boolean>> = _isAuthenticated.asStateFlow()

    private val _resetPasswordState = MutableStateFlow<State<Unit>>(State.Idle)
    val resetPasswordState: StateFlow<State<Unit>> = _resetPasswordState.asStateFlow()

    private val _verifyEmailState = MutableStateFlow<State<Unit>>(State.Idle)
    val verifyEmailState: StateFlow<State<Unit>> = _verifyEmailState.asStateFlow()

    private val _isEmailVerified = MutableStateFlow<State<Boolean>>(State.Idle)
    val isEmailVerified: StateFlow<State<Boolean>> = _isEmailVerified.asStateFlow()

    private val _registerState = MutableStateFlow<State<Unit>>(State.Idle)
    val registerState: StateFlow<State<Unit>> = _registerState.asStateFlow()
    private val _loginState = MutableStateFlow<State<Unit>>(State.Idle)
    val loginState: StateFlow<State<Unit>> = _loginState.asStateFlow()

    private val _logoutState = MutableStateFlow<State<Unit>>(State.Idle)
    val logoutState: StateFlow<State<Unit>> = _logoutState.asStateFlow()

    init {
        checkAuthStatus()
    }

    fun registerLender(email: String, password: String) {
        viewModelScope.launch {
            _registerState.value = State.Loading
            val result = registerUseCase(email, password)
            if (result.isSuccess) {
                _registerState.value = State.Success(Unit)
            } else {
                _registerState.value = State.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
            }
        }
    }

    fun verifyEmail() {
        viewModelScope.launch {
            _verifyEmailState.value = State.Loading
            val result = verifyEmailUseCase()
            if (result.isSuccess) {
                _verifyEmailState.value = State.Success(Unit)
            } else {
                _verifyEmailState.value =
                    State.Error(result.exceptionOrNull()?.message ?: "Failed to verify email")
            }
        }
    }

    fun checkEmailVerified() {
        viewModelScope.launch {
            val isVerified = isEmailVerifiedUseCase()
            if (isVerified) {
                _isEmailVerified.value = State.Success(true)
            } else {
                _isEmailVerified.value = State.Success(false)
            }
        }
    }
    private fun checkAuthStatus() {
        viewModelScope.launch {
            _currentUser.value = State.Loading
            try {
                getCurrentUserUseCase().collect { user ->
                    if (user != null) {
                        _currentUser.value = State.Success(user)
                        _isAuthenticated.value = State.Success(true)
                    } else {
                        _currentUser.value = State.Idle
                        _isAuthenticated.value = State.Success(false)
                    }
                }
            } catch (e: Exception) {
                Log.e("AuthViewModel", "Error getting current user: ${e.message}")
                _currentUser.value = State.Error(e.message ?: "Unknown Error")
                _isAuthenticated.value = State.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            Log.d("AuthViewModel", "Logging in: $email")
            _loginState.value = State.Loading
            val result = loginUseCase(email, password)
            val isVerified = isEmailVerifiedUseCase.invoke()
            if (result.isSuccess && isVerified) {
                Log.d("AuthViewModel", "Login success: $email")
                _isAuthenticated.value = State.Success(true)
                _loginState.value = State.Success(Unit)
            } else {
                Log.e("AuthViewModel", "Login failed: ${result.exceptionOrNull()?.message}")
                _loginState.value = State.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            Log.d("AuthViewModel", "Logging out")
            _logoutState.value = State.Loading
            val result = logoutUseCase.invoke()
            if (result.isSuccess) {
                Log.d("AuthViewModel", "Logout success")
                _isAuthenticated.value = State.Success(false)
                _logoutState.value = State.Success(Unit)
                _currentUser.value = State.Idle
                _loginState.value = State.Idle
                _registerState.value = State.Idle
            } else {
                Log.e("AuthViewModel", "Logout failed: ${result.exceptionOrNull()?.message}")
                _logoutState.value = State.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
            }
        }
    }

    fun resetPassword(email: String){
        viewModelScope.launch {
            Log.d("AuthViewModel", "Resetting password: $email")
            _resetPasswordState.value = State.Loading
            val result = resetPasswordUseCase.invoke(email)
            if(result.isSuccess){
                Log.d("AuthViewModel", "Reset password success: $email")
                _resetPasswordState.value = State.Success(Unit)
            }else{
                _resetPasswordState.value = State.Error(result.exceptionOrNull()?.message ?: "Unknown Error")
            }
        }
    }

    fun resetRegisterState() {
        Log.d("AuthViewModel", "Resetting register state")
        _registerState.value = State.Idle
    }

    fun resetLoginState() {
        Log.d("AuthViewModel", "Resetting login state")
        _loginState.value = State.Idle
    }
}
