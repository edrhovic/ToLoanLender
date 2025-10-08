package com.example.toloanlender.presentation.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.toloanlender.presentation.ui.screens.auth.ForgotPasswordScreen
import com.example.toloanlender.presentation.ui.screens.auth.LoginScreen
import com.example.toloanlender.presentation.ui.screens.auth.RegisterScreen
import com.example.toloanlender.presentation.ui.screens.auth.VerifyEmail
import com.example.toloanlender.presentation.ui.screens.lender.VerifyRegistrationScreen
import com.example.toloanlender.presentation.ui.screens.lender.HomeScreen
import com.example.toloanlender.presentation.ui.screens.lender.PendingScreen
import com.example.toloanlender.presentation.ui.screens.lender.ProfileScreen
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State

@Composable
fun AuthNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel,
) {
    NavHost(
        navController = navController,
        startDestination = AuthRoutes.Login.route,
    ) {
        composable(AuthRoutes.Login.route) {
            LoginScreen(navController, authViewModel)
        }
        composable(AuthRoutes.Register.route) {
            RegisterScreen(navController, authViewModel)
        }
        composable(AuthRoutes.ForgotPassword.route) {
            ForgotPasswordScreen(navController = navController, authViewModel = authViewModel)
        }
        composable(AuthRoutes.VerifyEmail.route) {
            VerifyEmail(navController, authViewModel)
        }
    }
}

@Composable
fun MainNavHost(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val currentUser by authViewModel.currentUser.collectAsState()
    val startDestination = when(currentUser) {
        is State.Success -> {
            val data = (currentUser as State.Success).data
            if(data.status == "pending"){
                Routes.Pending.route
            } else {
                Routes.Home.route
            }
        }
        else -> {
            Routes.VerifyRegistration.route
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Routes.VerifyRegistration.route) {
            VerifyRegistrationScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        composable(Routes.Home.route) {
            HomeScreen(
                navController = navController,
                modifier = Modifier,
                authViewModel = authViewModel
            )
        }
        composable(Routes.Profile.route) {
            ProfileScreen()
        }
        composable(Routes.Pending.route) {
            PendingScreen(
                modifier = Modifier,
                navController = navController,
                authViewModel = authViewModel
            )
        }
    }

}