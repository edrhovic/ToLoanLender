package com.example.toloanlender.presentation.navigation

import androidx.navigation.NavController


fun navigateTo(navController: NavController, route: String){
    navController.navigate(route){
        launchSingleTop=true
        restoreState=true
    }
}

fun navigateAndClearBackStack(navController: NavController, route: String) {
    navController.navigate(route) {
        popUpTo(0) {
            inclusive = true
        }
        launchSingleTop = true
    }
}
