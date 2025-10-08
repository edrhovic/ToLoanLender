package com.example.toloanlender.presentation.ui.screens.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.AuthRoutes
import com.example.toloanlender.presentation.navigation.navigateAndClearBackStack
import com.example.toloanlender.presentation.ui.components.LoadingIndicator
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State
import kotlinx.coroutines.delay

@Composable
fun VerifyEmail(
    navController: NavController,
    authViewModel: AuthViewModel,
) {
    val verifyEmailState by authViewModel.verifyEmailState.collectAsState()
    val isEmailVerified by authViewModel.isEmailVerified.collectAsState()

    LaunchedEffect(Unit) {
        authViewModel.verifyEmail()
    }

    LaunchedEffect(Unit) {
        while (true) {
            authViewModel.checkEmailVerified()
            delay(1000)
        }
    }

    LaunchedEffect(isEmailVerified) {
        if (isEmailVerified is State.Success && (isEmailVerified as State.Success<Boolean>).data) {
            navigateAndClearBackStack(navController, AuthRoutes.Login.route)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LoadingIndicator(message = "We've sent a link to your email. Please verify your Gmail account to continue.")
    }
}
