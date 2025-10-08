package com.example.toloanlender.presentation.ui.components

import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.toloanlender.presentation.ui.theme.ToLoanColors

@Composable
fun StepProgressIndicator(
    currentStep: Int,
    totalSteps: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)
    ) {
        for (step in 1..totalSteps) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        color = if (step <= currentStep) ToLoanColors.primaryBlue
                        else ToLoanColors.textGray.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(20.dp)
                    )
            ) {
                Text(
                    text = step.toString(),
                    color = ToLoanColors.white,
                    fontWeight = FontWeight.Bold
                )
            }

            if (step != totalSteps) {
                Box(
                    modifier = Modifier
                        .height(4.dp)
                        .width(50.dp)
                        .background(ToLoanColors.textGray.copy(alpha = 0.3f))
                        .align(Alignment.CenterVertically)
                )
            }
        }
    }
}


@Composable
fun LoadingIndicator(modifier: Modifier = Modifier, message: String? = null) {
    val dotSize = 12.dp
    val dotSpacing = 8.dp
    val animationDelay = 200

    val infiniteTransition = rememberInfiniteTransition(label = "bounce")

    val offsets = List(3) { index ->
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = -10f,
            animationSpec = infiniteRepeatable(
                animation = tween(
                    durationMillis = 600,
                    delayMillis = index * animationDelay,
                    easing = LinearOutSlowInEasing
                ),
                repeatMode = RepeatMode.Reverse
            ),
            label = "dot$index"
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            HeaderText(
                text = message,
                color = ToLoanColors.textGray,
                size = 18,
                fontWeight = FontWeight.Bold
            )

            SpacerHeight()

            Row(horizontalArrangement = Arrangement.spacedBy(dotSpacing)) {
                offsets.forEach { offset ->
                    Box(
                        modifier = Modifier
                            .size(dotSize)
                            .offset(y = offset.value.dp)
                            .background(ToLoanColors.primaryBlue, shape = CircleShape)
                    )
                }
            }
        }

    }
}
