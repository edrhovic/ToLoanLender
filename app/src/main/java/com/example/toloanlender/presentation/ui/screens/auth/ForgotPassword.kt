package com.example.toloanlender.presentation.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.AuthRoutes
import com.example.toloanlender.presentation.navigation.navigateAndClearBackStack
import com.example.toloanlender.presentation.ui.components.BodyText
import com.example.toloanlender.presentation.ui.components.CustomizedTextField
import com.example.toloanlender.presentation.ui.components.HeaderText
import com.example.toloanlender.presentation.ui.components.LoadingIndicator
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State

@Composable
fun ForgotPasswordScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    authViewModel: AuthViewModel,
) {


    val resetPasswordState by authViewModel.resetPasswordState.collectAsState()
    var email by rememberSaveable { mutableStateOf("") }


    when(resetPasswordState){
        is State.Success -> {
            navigateAndClearBackStack(navController, AuthRoutes.Login.route)
        }

        is State.Loading -> {
            LoadingIndicator(message = "Verifying...")
        }
        is State.Error -> {
            BodyText(
                text = (resetPasswordState as State.Error).message,
                color = ToLoanColors.red,
                size = 18,
                fontWeight = FontWeight.Normal)
        }
        else -> {}
    }


    Column (
        modifier = modifier
            .background(ToLoanColors.white)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Card(
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.elevatedCardElevation(5.dp),
            modifier = modifier
                .background(ToLoanColors.white)
                .fillMaxWidth(1f)
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(ToLoanColors.white)
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                HeaderText(
                    text = "Forgot your Password?",
                    color = ToLoanColors.black,
                    size = 25,
                    fontWeight = FontWeight.Bold
                )
                BodyText(
                    text = "Enter your email address and we'll send you a link to reset your password.",
                    color = ToLoanColors.textGray,
                    size = 18,
                    fontWeight = FontWeight.Normal
                )

                CustomizedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email",
                    placeholder = "Enter your email",
                    icon = Icons.Filled.Email,
                    modifier = Modifier.fillMaxWidth()
                )

                VerifyEmailButton(
                    isLoading = resetPasswordState is State.Loading,
                    isEnabled = resetPasswordState !is State.Loading
                ) {
                    authViewModel.resetPassword(email)
                }
            }
        }
    }

}

@Composable
fun VerifyEmailButton(
    isLoading: Boolean,
    isEnabled: Boolean,
    onClick :() -> Unit
) {
    Button(
        enabled = isEnabled,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(ToLoanColors.primaryBlue),
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .padding(top = 5.dp)
            .height(50.dp)
    ){
        if (isLoading) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = ToLoanColors.white,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(24.dp)
                )

                Spacer(Modifier.width(10.dp))

                Text(
                    text = "Verifying...",
                    color = ToLoanColors.white,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(start = 10.dp)
                )
            }
        } else {
            Text(
                text = "Verify Email",
                color = ToLoanColors.white,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        }
    }
}