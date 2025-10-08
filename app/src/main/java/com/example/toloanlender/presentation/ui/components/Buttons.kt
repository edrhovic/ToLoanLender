package com.example.toloanlender.presentation.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.toloanlender.presentation.ui.theme.ToLoanColors

@Composable
fun NextButton(
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onNextClick: () -> Unit
) {
    Button(
        onClick = onNextClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(ToLoanColors.primaryBlue),
        enabled = enabled
    ) {
        Text("Next", color = ToLoanColors.white)
    }
}

@Composable
fun CustomizedButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    text: String,
    loadingText: String,
    enabled: Boolean,
    isLoading: Boolean
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(ToLoanColors.primaryBlue),
        shape = RoundedCornerShape(10.dp),
        elevation = ButtonDefaults.elevatedButtonElevation(4.dp),
        enabled = enabled,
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

                Spacer(Modifier.width(10.dp))

                HeaderText(
                    loadingText,
                    ToLoanColors.white,
                    18,
                    FontWeight.Bold
                )
            }
        } else {
            Text(
                text = text,
                color = ToLoanColors.white,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}