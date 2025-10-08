package com.example.toloanlender.presentation.ui.components
import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.net.Uri
import android.widget.DatePicker
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.toloanlender.presentation.ui.screens.lender.ImageField
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import java.util.Calendar

@Composable
fun StepOneBasicInfo(
    firstName: String,
    middleName: String,
    lastName: String,
    contactNumber: String,
    onFirstNameChange: (String) -> Unit,
    onMiddleNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onContactChange: (String) -> Unit,
    onNextClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.elevatedCardElevation(5.dp),
        colors = CardDefaults.cardColors(ToLoanColors.white),
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically)
        ) {
            SpacerHeight()
            Text("Basic Information", fontWeight = FontWeight.Bold, fontSize = 25.sp, color = ToLoanColors.black)
            Text(
                "Enter your basic personal information to get started with the verification process.",
                fontSize = 14.sp, color = ToLoanColors.black, textAlign = TextAlign.Center
            )

            LabeledTextField(firstName, onFirstNameChange, "First Name", "Enter your first name")
            LabeledTextField(middleName, onMiddleNameChange, "Middle Name (Optional)", "Enter your middle name")
            LabeledTextField(lastName, onLastNameChange, "Last Name", "Enter your last name")
            LabeledTextField(contactNumber, onContactChange, "Contact Number", "Enter your contact number")

            SpacerHeight()

            NextButton(enabled = firstName.isNotBlank() &&
                    middleName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    contactNumber.isNotBlank()) {
                onNextClick()
            }

            SpacerHeight()
        }
    }
}

@SuppressLint("DefaultLocale")
@Composable
fun StepTwoPersonalDetails(
    birthdate: String,
    age: String,
    gender: String,
    address: String,
    onBirthdateSelected: (String, String) -> Unit,
    onGenderChange: (String) -> Unit,
    onAddressChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit
) {
    val context = LocalContext.current
    val maxDate = remember { Calendar.getInstance().apply { add(Calendar.YEAR, -21) }.timeInMillis }
    val datePickerDialog = remember {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            context,
            { _: DatePicker, y: Int, m: Int, d: Int ->
                val pickedDate = Calendar.getInstance().apply { set(y, m, d) }
                var userAge = Calendar.getInstance().get(Calendar.YEAR) - pickedDate.get(Calendar.YEAR)
                if (Calendar.getInstance().get(Calendar.DAY_OF_YEAR) < pickedDate.get(Calendar.DAY_OF_YEAR)) userAge--
                onBirthdateSelected(String.format("%04d-%02d-%02d", y, m + 1, d), userAge.toString())
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).apply { datePicker.maxDate = maxDate }
    }

    Card(
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.elevatedCardElevation(5.dp),
        colors = CardDefaults.cardColors(ToLoanColors.white),
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SpacerHeight()
            Text("Personal Details", fontWeight = FontWeight.Bold, fontSize = 25.sp, color = ToLoanColors.black)
            Text(
                "Complete your personal details to finish verification.",
                fontSize = 14.sp, color = ToLoanColors.black, textAlign = TextAlign.Center
            )

            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 5.dp)) {
                Text(
                    text = "Birthdate",
                    color = ToLoanColors.textGray,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                OutlinedTextField(
                    value = birthdate,
                    onValueChange = {},
                    readOnly = true,
                    placeholder = { Text("Select your birthdate") },
                    trailingIcon = {
                        Icon(
                            Icons.Filled.CalendarMonth, contentDescription = "Calendar",
                            modifier = Modifier.clickable { datePickerDialog.show() })
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ToLoanColors.primaryBlue,
                        unfocusedBorderColor = ToLoanColors.primaryBlue,
                    ),
                    modifier = Modifier
                        .background(ToLoanColors.white)
                        .fillMaxWidth()
                )
            }

            LabeledTextField(age, {}, "Age", isEnabled = false)
            GenderDropDown(gender, onGenderChange, Modifier.fillMaxWidth())
            LabeledTextField(address, onAddressChange, "Address", "Enter your address")

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(onClick = onBackClick, modifier = Modifier.weight(1f)) { Text("Back") }
                NextButton(enabled = birthdate.isNotBlank() &&
                        age.isNotBlank() &&
                        gender.isNotBlank() &&
                        address.isNotBlank(), modifier = Modifier.weight(1f)) {
                    onNextClick()
                }
            }
        }
    }
}

@Composable
fun StepThreeDocuments(
    idType: String,
    frontIdUri: Uri?,
    backIdUri: Uri?,
    onIdTypeChange: (String) -> Unit,
    onFrontChange: (Uri) -> Unit,
    onBackChange: (Uri) -> Unit,
    onBackClick: () -> Unit,
    onNextClick: () -> Unit
) {
    var validationError by remember { mutableStateOf<String?>(null) }

    Card(
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.elevatedCardElevation(5.dp),
        colors = CardDefaults.cardColors(ToLoanColors.white),
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            SpacerHeight()

            Text(
                "Upload Documents",
                fontWeight = FontWeight.Bold,
                fontSize = 25.sp,
                color = ToLoanColors.black
            )

            Text(
                "Upload clear photos of your valid ID. Make sure all details are visible and readable.",
                fontSize = 14.sp,
                color = ToLoanColors.black,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 10.dp)
            )

            // Warning card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 5.dp),
                colors = CardDefaults.cardColors(
                    containerColor = ToLoanColors.primaryBlue.copy(alpha = 0.1f)
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "ℹ️",
                        fontSize = 20.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = "Your Front ID will be automatically validated to ensure it matches the selected ID type.",
                        fontSize = 12.sp,
                        color = ToLoanColors.textGray,
                        lineHeight = 16.sp
                    )
                }
            }

            IdTypeDropDown(idType, onIdTypeChange, Modifier.fillMaxWidth())

            if (validationError != null) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = ToLoanColors.red.copy(alpha = 0.1f)
                    ),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = "❌",
                            fontSize = 20.sp,
                            modifier = Modifier.padding(end = 8.dp)
                        )
                        Text(
                            text = validationError!!,
                            fontSize = 13.sp,
                            color = ToLoanColors.red,
                            lineHeight = 18.sp
                        )
                    }
                }
            }

            ImageField(
                label = "Front ID",
                imageUri = frontIdUri,
                idType = idType.takeIf { it.isNotBlank() },
                onImageSelected = { uri ->
                    validationError = null
                    onFrontChange(uri)
                },
                onValidationError = { error ->
                    validationError = error
                    onFrontChange(Uri.EMPTY)
                }
            )

            ImageField(
                label = "Back ID",
                imageUri = backIdUri,
                idType = null,  // No validation for back ID
                onImageSelected = onBackChange
            )

            SpacerHeight()

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onBackClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text("Back")
                }

                NextButton(
                    enabled = frontIdUri != null && backIdUri != null,
                    modifier = Modifier.weight(1f)
                ) {
                    onNextClick()
                }
            }

            SpacerHeight()
        }
    }
}

@Composable
fun UploadPermitStep(
    permitUri: Uri?,
    onPermitChange: (Uri?) -> Unit,
    onBackClick: () -> Unit,
    onSubmitClick: () -> Unit,
    isLoading: Boolean
) {
    Column {
        Card(
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.elevatedCardElevation(5.dp),
            colors = CardDefaults.cardColors(ToLoanColors.white),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SpacerHeight()

                Text(
                    text = "Upload your permit",
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    color = ToLoanColors.black
                )

                Text(
                    text = "Please provide at least one of the required permits: Local Business Permit, BIR Registration, or SEC/DTI Registration.",
                    fontSize = 14.sp,
                    color = ToLoanColors.black,
                    textAlign = TextAlign.Center
                )

                ImageField("Permit", imageUri = permitUri, onImageSelected = onPermitChange)

                SpacerHeight()

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onBackClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = ToLoanColors.primaryBlue
                        )
                    ) {
                        Text("Back")
                    }

                    Button(
                        onClick = onSubmitClick,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(ToLoanColors.primaryBlue),
                        enabled = permitUri != null
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = ToLoanColors.white,
                                modifier = Modifier.size(24.dp)
                            )
                        } else {
                            Text("Submit", color = ToLoanColors.white)
                        }
                    }
                }

                SpacerHeight()
            }
        }
    }
}