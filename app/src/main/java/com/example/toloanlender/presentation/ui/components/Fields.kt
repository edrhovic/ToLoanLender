package com.example.toloanlender.presentation.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.toloanlender.presentation.ui.theme.ToLoanColors

@Composable
fun LabeledTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    isError: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    isEnabled: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(horizontal = 20.dp, vertical = 5.dp)) {
        Text(
            text = label,
            color = if (isError) ToLoanColors.red else ToLoanColors.textGray,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            enabled = isEnabled,
            isError = isError,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = if (isError) ToLoanColors.red else ToLoanColors.primaryBlue,
                unfocusedBorderColor = if (isError) ToLoanColors.red else ToLoanColors.primaryBlue,
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}
@Composable
fun CustomizedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    icon: ImageVector?,
    isError: Boolean = false,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        label = { Text(label, color = ToLoanColors.textGray) },
        leadingIcon = {
            icon?.let {
                Icon(it, contentDescription = "UsernameIcon",
                    tint = ToLoanColors.textGray)
            }
        },
        placeholder = { Text(placeholder, color = ToLoanColors.textGray) },
        shape = RoundedCornerShape(5.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = if(isError) ToLoanColors.red else ToLoanColors.primaryBlue,
            unfocusedBorderColor = if(isError) ToLoanColors.red else ToLoanColors.primaryBlue,
        ),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp)
    )
}

@Composable
fun PasswordTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    icon: ImageVector?,
    isPasswordVisible: Boolean,
    onVisibilityChange: (Boolean) -> Unit,
    isError: Boolean = false,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        label = { Text(label, color = ToLoanColors.textGray) },
        leadingIcon = {
            icon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = "PasswordIcon",
                    tint = ToLoanColors.textGray
                )
            }
        },
        trailingIcon = { Icon(
            imageVector = if(isPasswordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
            contentDescription = if(isPasswordVisible) "Hide Password" else "Show Password",
            tint = ToLoanColors.textGray,
            modifier = modifier.clickable { onVisibilityChange(!isPasswordVisible) }
        )},
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = if(isError) ToLoanColors.red else ToLoanColors.primaryBlue,
            unfocusedBorderColor = if(isError) ToLoanColors.red else ToLoanColors.primaryBlue,
        ),
        visualTransformation = if(isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        placeholder = { Text(placeholder, color = ToLoanColors.textGray) },
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)
    )
}