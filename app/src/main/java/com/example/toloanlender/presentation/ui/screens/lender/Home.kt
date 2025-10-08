package com.example.toloanlender.presentation.ui.screens.lender

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.Routes
import com.example.toloanlender.presentation.navigation.navigateAndClearBackStack
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State

@Composable
fun HomeScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel
) {

    val currentUser by authViewModel.currentUser.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Home Screen")
    }
}