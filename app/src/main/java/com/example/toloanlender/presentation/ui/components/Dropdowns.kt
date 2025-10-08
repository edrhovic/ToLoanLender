package com.example.toloanlender.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.toloanlender.presentation.ui.theme.ToLoanColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GenderDropDown(
    gender: String,
    onGenderChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val options by remember { mutableStateOf(listOf("Male", "Female")) }
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Column {
            Text(text = "Gender", color = ToLoanColors.textGray)
            OutlinedTextField(
                value = gender,
                onValueChange = {},
                readOnly = true,
                placeholder = { Text("Select your gender") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ToLoanColors.primaryBlue,
                    unfocusedBorderColor = ToLoanColors.primaryBlue,
                ),
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
        }

        ExposedDropdownMenu(
            modifier = Modifier.background(ToLoanColors.white),
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            options.forEach { gender ->
                DropdownMenuItem(
                    text = { Text(gender) },
                    onClick = {
                        onGenderChange(gender)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdTypeDropDown(
    selectedStatus: String,
    onStatusChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val options by remember { mutableStateOf(listOf(
        "Passport",
        "National Id",
        "Driver's License",
        "Unified Multi-Purpose ID (UMID)",
        "SSS ID"
    )) }
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
    ) {
        Column {
            Text(text = "Id Type", color = ToLoanColors.textGray)
            OutlinedTextField(
                value = selectedStatus,
                onValueChange = {},
                readOnly = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = ToLoanColors.primaryBlue,
                    unfocusedBorderColor = ToLoanColors.primaryBlue,
                ),
                placeholder = { Text("Id Type") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
        }

        ExposedDropdownMenu(
            modifier = Modifier.background(ToLoanColors.white),
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { status ->
                DropdownMenuItem(
                    text = { Text(status) },
                    onClick = {
                        onStatusChange(status)
                        expanded = false
                    }
                )
            }
        }
    }
}