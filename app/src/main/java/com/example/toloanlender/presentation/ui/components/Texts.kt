package com.example.toloanlender.presentation.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun HeaderText(text: String?, color: Color, size: Int, fontWeight: FontWeight, modifier: Modifier = Modifier) {
    text?.let {
        Text(
            text = it,
            color = color,
            fontWeight = fontWeight,
            fontSize = size.sp,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineLarge,
            fontFamily = FontFamily.SansSerif,
            modifier = modifier
        )
    }
}

@Composable
fun BodyText(text: String, color: Color, size: Int, fontWeight: FontWeight, modifier: Modifier = Modifier) {
    Text(
        text = text,
        color = color,
        fontWeight = fontWeight,
        textAlign = TextAlign.Center,
        fontSize = size.sp,
        lineHeight = 20.sp,
        fontFamily = FontFamily.SansSerif,
        modifier = modifier.padding(horizontal = 20.dp),
    )
}
