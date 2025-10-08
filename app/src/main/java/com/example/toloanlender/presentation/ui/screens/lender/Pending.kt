package com.example.toloanlender.presentation.ui.screens.lender

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.toloanlender.presentation.navigation.AuthRoutes
import com.example.toloanlender.presentation.navigation.navigateAndClearBackStack
import com.example.toloanlender.presentation.ui.components.HeaderText
import com.example.toloanlender.presentation.ui.components.PendingCard
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.utils.State

@Composable
fun PendingScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel
) {
    var isLoading by remember { mutableStateOf(false)}

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        PendingCard()

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your verification is still pending. You can logout and return later.",
            color = ToLoanColors.textGray,
            fontSize = 16.sp,
            modifier = Modifier.padding(horizontal = 20.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
               isLoading = true
                authViewModel.logout()
                isLoading = false
            },
            colors = ButtonDefaults.buttonColors(ToLoanColors.primaryBlue),
            shape = RoundedCornerShape(10.dp),
            elevation = ButtonDefaults.elevatedButtonElevation(4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp)
        ) {
            if (isLoading) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator(
                        color = ToLoanColors.white,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                            .size(24.dp)
                    )

                }
            } else {
                Text(
                    text = "Logout",
                    color = ToLoanColors.white,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}
