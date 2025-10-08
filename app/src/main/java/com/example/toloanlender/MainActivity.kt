package com.example.toloanlender

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.example.toloanlender.presentation.ui.components.BottomBar
import com.example.toloanlender.presentation.navigation.AuthNavHost
import com.example.toloanlender.presentation.navigation.MainNavHost
import com.example.toloanlender.presentation.ui.components.LoadingIndicator
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToLoanLender()
        }
    }
}


@Composable
fun ToLoanLender(modifier: Modifier = Modifier) {
    val authViewModel: AuthViewModel = hiltViewModel()
    val authState by authViewModel.isAuthenticated.collectAsState()

    when(authState) {
        State.Loading -> {
            LoadingIndicator()
        }
        is State.Success -> {
            if ((authState as State.Success<Boolean>).data) {
                val mainNavController = rememberNavController()
                Scaffold(
                    bottomBar = { BottomBar(mainNavController, authViewModel = authViewModel) }
                ){
                    MainNavHost(
                        navController = mainNavController,
                        modifier = Modifier.padding(it),
                        authViewModel = authViewModel
                    )
                }
            } else {
                val authNavController = rememberNavController()
                AuthNavHost(
                    navController = authNavController,
                    authViewModel = authViewModel
                )
            }
        }
        is State.Error -> {
            Text(text = (authState as State.Error).message)

        }
        State.Idle -> { }
    }
}
