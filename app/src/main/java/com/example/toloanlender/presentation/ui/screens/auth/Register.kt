@file:Suppress("DEPRECATION")

package com.example.toloanlender.presentation.ui.screens.auth

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.AuthRoutes
import com.example.toloanlender.presentation.navigation.navigateTo
import com.example.toloanlender.presentation.ui.components.AgreementSection
import com.example.toloanlender.presentation.ui.components.CustomizedButton
import com.example.toloanlender.presentation.ui.components.ErrorSection
import com.example.toloanlender.presentation.ui.components.FormSection
import com.example.toloanlender.presentation.ui.components.LoadingIndicator
import com.example.toloanlender.presentation.ui.components.LoginSection
import com.example.toloanlender.presentation.ui.components.LogoSection
import com.example.toloanlender.presentation.ui.components.SpacerHeight
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.utils.State

@Composable
fun RegisterScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val registerState by authViewModel.registerState.collectAsState()
    var email by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }
    var isPasswordVisible by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val isFormValid by remember {
        derivedStateOf {
            email.isNotBlank() &&
                    password.isNotBlank() &&
                    registerState !is State.Loading
        }
    }

    LaunchedEffect(registerState) {
        when{
            registerState is State.Success -> {
                navigateTo(navController, AuthRoutes.VerifyEmail.route)
                authViewModel.resetRegisterState()
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ToLoanColors.white)
            .windowInsetsPadding(WindowInsets.systemBars)
            .verticalScroll(scrollState)
            .imePadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        RegisterCard(
            email = email,
            onEmailChange = { email = it },
            password = password,
            onPasswordChange = { password = it },
            isPasswordVisible = isPasswordVisible,
            onVisibilityChange = { isPasswordVisible = it },
            registerState = registerState,
            isFormValid = isFormValid,
            onRegisterClick = {
                keyboardController?.hide()
                authViewModel.registerLender(email, password)
            },
            onLoginClick = { navigateTo(navController, AuthRoutes.Login.route) },
            onTermsClick = { navigateTo(navController, "") },
            onPrivacyClick = { navigateTo(navController, "") },
            context = context,
            modifier = modifier
        )
    }
}

@Composable
private fun RegisterCard(
    modifier: Modifier = Modifier,
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    isPasswordVisible: Boolean,
    onVisibilityChange: (Boolean) -> Unit,
    registerState: State<*>,
    isFormValid: Boolean,
    onRegisterClick: () -> Unit,
    onLoginClick: () -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    isError: Boolean = registerState is State.Error,
    context: Context,
) {
    Card(
        colors = CardDefaults.cardColors(ToLoanColors.white),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.elevatedCardElevation(4.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LogoSection("Create Account", "Join us today and start your journey as a Lender!", context)

            FormSection(
                email = email,
                onEmailChange = onEmailChange,
                password = password,
                onPasswordChange = onPasswordChange,
                isPasswordVisible = isPasswordVisible,
                onVisibilityChange = onVisibilityChange,
                isError = isError
            )

            CustomizedButton(
                text = "Create Account",
                loadingText = "Creating...",
                isLoading = registerState is State.Loading,
                enabled = isFormValid,
                onClick = onRegisterClick
            )

            ErrorSection(registerState = registerState)

            SpacerHeight()

            LoginSection(onLoginClick = onLoginClick)

            AgreementSection(
                onTermsClick = onTermsClick,
                onPrivacyClick = onPrivacyClick
            )
        }
    }
}
