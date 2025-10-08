package com.example.toloanlender.presentation.ui.screens.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.AuthRoutes
import com.example.toloanlender.presentation.navigation.navigateTo
import com.example.toloanlender.presentation.ui.components.AgreementText
import com.example.toloanlender.presentation.ui.components.BodyText
import com.example.toloanlender.presentation.ui.components.CustomizedButton
import com.example.toloanlender.presentation.ui.components.CustomizedTextField
import com.example.toloanlender.presentation.ui.components.LogoSection
import com.example.toloanlender.presentation.ui.components.PasswordTextField
import com.example.toloanlender.presentation.ui.components.SpacerHeight
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State

@Composable
fun LoginScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val keyBoardController = LocalSoftwareKeyboardController.current
    val loginState by authViewModel.loginState.collectAsState()
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var isVisible by rememberSaveable { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf("") }
    val localContext = LocalContext.current
    val scrollState = rememberScrollState()


    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ToLoanColors.white)
            .windowInsetsPadding(WindowInsets.systemBars)
            .imePadding()
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Card(
            colors = CardDefaults.cardColors(ToLoanColors.white),
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.elevatedCardElevation(4.dp),
            modifier = modifier
                .fillMaxWidth()
                .padding(20.dp),
        ) {

            Column(
                modifier = modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LogoSection(
                    headerText = "Welcome back!",
                    bodyText = "Log in to your account",
                    context = localContext
                )

                CustomizedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = "Email",
                    placeholder = "Enter your email",
                    icon = Icons.Filled.Email,
                    isError = errorMessage.isNotEmpty()
                )

                SpacerHeight()

                PasswordTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Password",
                    placeholder = "Enter your password",
                    isPasswordVisible = isVisible,
                    onVisibilityChange = { isVisible = it },
                    icon = Icons.Filled.Lock,
                    isError = errorMessage.isNotEmpty()
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(end = 20.dp, top = 10.dp),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    BodyText(
                        "Forgot Password?",
                        ToLoanColors.primaryBlue,
                        18,
                        FontWeight.Bold,
                        modifier = Modifier.clickable {
                            navigateTo(navController, AuthRoutes.ForgotPassword.route)
                        }
                    )
                }

                SpacerHeight()

                CustomizedButton(
                    text = "Log In",
                    loadingText = "Logging in...",
                    isLoading = loginState is State.Loading,
                    enabled = loginState !is State.Loading,
                    onClick = {
                        if (email.isNotBlank() && password.isNotBlank()) {
                            keyBoardController?.hide()
                            authViewModel.login(email, password)
                            errorMessage = ""
                            email = ""
                            password = ""
                        } else {
                            errorMessage = "Please fill in all fields"
                        }
                    }
                )

                SpacerHeight()

                if (loginState is State.Error) {
                    Text(
                        text = (loginState as State.Error).message,
                        color = ToLoanColors.red,
                        fontSize = 18.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    BodyText(
                        "Don't have an account? ",
                        ToLoanColors.textGray,
                        18,
                        FontWeight.Normal
                    )
                    BodyText(
                        "Sign up",
                        ToLoanColors.primaryBlue,
                        18,
                        FontWeight.Bold,
                        modifier = Modifier.clickable {
                            navigateTo(navController, AuthRoutes.Register.route)
                        }
                    )
                }

                SpacerHeight()

                HorizontalDivider(
                    thickness = 1.dp,
                    color = ToLoanColors.textGray,
                    modifier = Modifier.padding(start = 20.dp, end = 20.dp)
                )

                AgreementText(
                    purpose = "By logging in",
                    onTermsClick = {
                        // navigateTo(navController, Routes.TermsOfService.route)
                    },
                    onPrivacyClick = {
                        // navigateTo(navController, Routes.PrivacyPolicy.route)
                    }
                )

                SpacerHeight()
            }
        }
    }
}