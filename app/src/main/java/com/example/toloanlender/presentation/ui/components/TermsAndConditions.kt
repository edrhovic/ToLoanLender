package com.example.toloanlender.presentation.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.toloanlender.presentation.ui.theme.ToLoanColors

@Composable
fun TermsAndConditions(
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    Row(modifier = Modifier.padding(8.dp)) {
        Checkbox(
            checked = isChecked,
            onCheckedChange = onCheckedChange
        )

        val annotatedText = buildAnnotatedString {
            append("I certify that I am at least 21 years old and that I agree to the ")

            pushStringAnnotation(tag = "TERMS", annotation = "terms")
            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.primaryBlue,
                )
            ) {
                append("Terms and Policies")
            }
            pop()

            append(" and ")

            pushStringAnnotation(tag = "PRIVACY", annotation = "privacy")
            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.primaryBlue
                )
            ) {
                append("Privacy Policy")
            }
            pop()

            append(". This service is for the Philippines only.")
        }

        ClickableText(
            text = annotatedText,
            style = MaterialTheme.typography.bodyMedium,
            onClick = { offset ->
                annotatedText.getStringAnnotations(offset, offset)
                    .firstOrNull()?.let { annotation ->
                        when (annotation.tag) {
                            "TERMS" -> onTermsClick()
                            "PRIVACY" -> onPrivacyClick()
                        }
                    }
            }
        )
    }
}


@Composable
fun AgreementText(
    purpose: String,
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    val annotatedText = remember(purpose) {
        buildAnnotatedString {
            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.textGray,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal,
                )
            ) {
                append("$purpose, you agree to our ")
            }

            pushStringAnnotation(tag = "TERMS", annotation = "terms")
            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.primaryBlue,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            ) {
                append("Terms of Service")
            }
            pop()

            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.textGray,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )
            ) {
                append(" and ")
            }

            pushStringAnnotation(tag = "PRIVACY", annotation = "privacy")
            withStyle(
                style = SpanStyle(
                    color = ToLoanColors.primaryBlue,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            ) {
                append("Privacy Policy")
            }
            pop()
        }
    }

    ClickableText(
        text = annotatedText,
        onClick = { offset ->
            annotatedText.getStringAnnotations(tag = "TERMS", start = offset, end = offset)
                .firstOrNull()?.let { onTermsClick() }

            annotatedText.getStringAnnotations(tag = "PRIVACY", start = offset, end = offset)
                .firstOrNull()?.let { onPrivacyClick() }
        },
        style = MaterialTheme.typography.bodySmall.copy(
            fontFamily = FontFamily.SansSerif,
            textAlign = TextAlign.Center,
            lineHeight = 25.sp
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    )
}