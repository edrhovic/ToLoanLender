package com.example.toloanlender.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Routes(
    val route: String,
    val icon: ImageVector? = null,
    val routeName: String
){

    object Home: Routes("home", Icons.Filled.Home, "Home")
    object Profile: Routes("profile", Icons.Filled.AccountCircle, "Profile")
    object Pending: Routes("pending", null, "Pending")

    object VerifyRegistration: Routes("verify_registration", null, "Verify Registration")

}

val authenticatedBottomBarItems = listOf(
    Routes.Home,
    Routes.Profile
)

sealed class AuthRoutes(
    val route: String
){
    object Login: AuthRoutes("login")
    object Register: AuthRoutes("register")
    object ForgotPassword: AuthRoutes("forgot_password")
    object VerifyEmail: AuthRoutes("verify_email")


}