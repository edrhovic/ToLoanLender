package com.example.toloanlender.presentation.ui.components

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.toloanlender.R
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.utils.State

@Composable
fun LoginSection(onLoginClick: () -> Unit) {
    BodyText("Already have an account?", ToLoanColors.textGray, 18, FontWeight.Normal)
    Spacer(Modifier.height(5.dp))
    BodyText(
        "Log In",
        ToLoanColors.primaryBlue,
        18,
        FontWeight.Bold,
        modifier = Modifier.clickable { onLoginClick() }
    )
    SpacerHeight()
}

@Composable
fun AgreementSection(
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    HorizontalDivider(
        thickness = 0.5.dp,
        color = ToLoanColors.textGray,
        modifier = Modifier.padding(start = 20.dp, end = 20.dp)
    )

    AgreementText(
        purpose = "By creating an account",
        onTermsClick = onTermsClick,
        onPrivacyClick = onPrivacyClick
    )
}

@Composable
fun ErrorSection(registerState: State<*>) {
    if (registerState is State.Error) {
        BodyText(
            text = registerState.message,
            color = ToLoanColors.red,
            size = 18,
            fontWeight = FontWeight.Normal,
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 4.dp)
                .fillMaxWidth()
        )
    }
}


@Composable
fun LogoSection(
    headerText: String,
    bodyText: String,
    context: Context
) {
    AsyncImage(
        model = ImageRequest.Builder(context)
            .data(R.drawable.tuloanlogo)
            .crossfade(true)
            .build(),
        contentDescription = "To Loan Logo",
        contentScale = ContentScale.Fit,
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(top = 20.dp)
    )

    HeaderText(
        headerText,
        ToLoanColors.black,
        30,
        FontWeight.Bold
    )

    BodyText(bodyText, ToLoanColors.textGray, 18, FontWeight.Normal)

    SpacerHeight()
}


@Composable
fun FormSection(
    email: String,
    onEmailChange: (String) -> Unit,
    password: String,
    onPasswordChange: (String) -> Unit,
    isPasswordVisible: Boolean,
    isError: Boolean = false,
    onVisibilityChange: (Boolean) -> Unit
) {
    CustomizedTextField(
        value = email,
        onValueChange = onEmailChange,
        label = "Email",
        placeholder = "Enter your email",
        icon = Icons.Filled.Email,
        isError = isError
    )

    SpacerHeight()

    PasswordTextField(
        value = password,
        onValueChange = onPasswordChange,
        label = "Password",
        placeholder = "Enter your password",
        isPasswordVisible = isPasswordVisible,
        onVisibilityChange = onVisibilityChange,
        icon = Icons.Filled.Lock,
        isError = isError
    )

    SpacerHeight()
}