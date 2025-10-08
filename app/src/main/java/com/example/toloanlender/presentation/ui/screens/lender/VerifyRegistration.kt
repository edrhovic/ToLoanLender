package com.example.toloanlender.presentation.ui.screens.lender

import android.Manifest
import android.annotation.SuppressLint
import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.toloanlender.domain.models.RegisterDataInput
import com.example.toloanlender.presentation.navigation.Routes
import com.example.toloanlender.presentation.navigation.navigateAndClearBackStack
import com.example.toloanlender.presentation.ui.components.*
import com.example.toloanlender.presentation.ui.theme.ToLoanColors
import com.example.toloanlender.presentation.viewmodels.AuthViewModel
import com.example.toloanlender.presentation.viewmodels.VerifyRegistrationVM
import com.example.toloanlender.utils.IdValidationManager
import com.example.toloanlender.utils.State
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun VerifyRegistrationScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel,
    verifyRegistrationVM: VerifyRegistrationVM = hiltViewModel()
) {
    val scrollState = rememberScrollState()
    val context = LocalContext.current
    val verificationState by verifyRegistrationVM.verifyRegistrationState.collectAsState()
    var currentStep by rememberSaveable { mutableIntStateOf(1) }

    var firstName by rememberSaveable { mutableStateOf("") }
    var middleName by rememberSaveable { mutableStateOf("") }
    var lastName by rememberSaveable { mutableStateOf("") }
    var gender by rememberSaveable { mutableStateOf("") }
    var birthdate by rememberSaveable { mutableStateOf("") }
    var age by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var contactNumber by rememberSaveable { mutableStateOf("") }
    var frontIdUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    var backIdUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    var permitUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    var idType by rememberSaveable { mutableStateOf("") }

    val isLoading = verificationState is State.Loading

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ToLoanColors.white)
            .verticalScroll(scrollState)
            .padding(vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        LaunchedEffect(verificationState) {
            if (verificationState is State.Success) {
                navigateAndClearBackStack(navController, Routes.Pending.route)
            }
        }

        StepProgressIndicator(currentStep = currentStep, totalSteps = 4)

        when (currentStep) {
            1 -> StepOneBasicInfo(
                firstName, middleName, lastName, contactNumber,
                onFirstNameChange = { firstName = it },
                onMiddleNameChange = { middleName = it },
                onLastNameChange = { lastName = it },
                onContactChange = { contactNumber = it },
                onNextClick = { currentStep = 2 }
            )

            2 -> StepTwoPersonalDetails(
                birthdate, age, gender, address,
                onBirthdateSelected = { b, a -> birthdate = b; age = a },
                onGenderChange = { gender = it },
                onAddressChange = { address = it },
                onBackClick = { currentStep = 1 },
                onNextClick = { currentStep = 3 }
            )

            3 -> StepThreeDocuments(
                idType, frontIdUri, backIdUri,
                onIdTypeChange = { idType = it },
                onFrontChange = { frontIdUri = it },
                onBackChange = { backIdUri = it },
                onBackClick = { currentStep = 2 },
                onNextClick = { currentStep = 4 }
            )

            4 -> UploadPermitStep(
                permitUri,
                onPermitChange = { permitUri = it },
                onBackClick = { currentStep = 3 },
                onSubmitClick = {
                    verifyRegistrationVM.verifyRegistration(
                        registerData = RegisterDataInput(
                            firstName = firstName,
                            middleName = middleName,
                            lastName = lastName,
                            age = age,
                            birthDate = birthdate,
                            address = address,
                            gender = gender,
                            contactNumber = contactNumber,
                            permitImage = permitUri!!,
                            frontId = frontIdUri!!,
                            backId = backIdUri!!,
                            idType = idType
                        ),
                        context = context
                    )
                },
                isLoading = isLoading
            )
        }
    }
}

@SuppressLint("CoroutineCreationDuringComposition")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageField(
    label: String,
    imageUri: Uri?,
    idType: String? = null,
    onImageSelected: (Uri) -> Unit,
    onValidationError: ((String) -> Unit)? = null
) {
    val context = LocalContext.current
    val tempUri = remember { mutableStateOf<Uri?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var isValidating by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()

    val galleryLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            // Show loading state
            isValidating = true

            CoroutineScope(Dispatchers.IO).launch {
                val detectedText = IdValidationManager.getDetectedText(context, it)
                withContext(Dispatchers.Main) {
                    Log.d("OCR_DEBUG", "Detected text: $detectedText")
                    Toast.makeText(context, "Check Logcat for detected text", Toast.LENGTH_SHORT).show()
                }
            }

            // Validate only for Front ID
            if (label.contains("Front", ignoreCase = true) && !idType.isNullOrBlank()) {
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val isValid = IdValidationManager.validateID(context, it, idType)

                        withContext(Dispatchers.Main) {
                            isValidating = false

                            if (isValid) {
                                onImageSelected(it)
                                Toast.makeText(
                                    context,
                                    "✓ Valid $idType detected!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                // Try to detect what ID it actually is
                                CoroutineScope(Dispatchers.IO).launch {
                                    val detectedType = IdValidationManager.detectIdType(context, it)

                                    withContext(Dispatchers.Main) {
                                        val errorMessage = if (detectedType != null) {
                                            "Invalid ID! Detected: $detectedType but expected: $idType"
                                        } else {
                                            "Invalid or unclear ID image. Please upload a clearer photo of your $idType"
                                        }

                                        Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                                        onValidationError?.invoke(errorMessage)
                                    }
                                }
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            isValidating = false
                            Toast.makeText(
                                context,
                                "Validation error. Please try again.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            } else {
                isValidating = false
                onImageSelected(it)
            }
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && tempUri.value != null) {
            val uri = tempUri.value!!

            isValidating = true

            if (label.contains("Front", ignoreCase = true) && !idType.isNullOrBlank()) {
                CoroutineScope(Dispatchers.IO).launch {
                    try {
                        val isValid = IdValidationManager.validateID(context, uri, idType)

                        withContext(Dispatchers.Main) {
                            isValidating = false

                            if (isValid) {
                                onImageSelected(uri)
                                Toast.makeText(
                                    context,
                                    "✓ Valid $idType detected!",
                                    Toast.LENGTH_SHORT
                                ).show()
                            } else {
                                // Try to detect what ID it actually is
                                CoroutineScope(Dispatchers.IO).launch {
                                    val detectedType = IdValidationManager.detectIdType(context, uri)

                                    withContext(Dispatchers.Main) {
                                        val errorMessage = if (detectedType != null) {
                                            "Invalid ID! Detected: $detectedType but expected: $idType"
                                        } else {
                                            "Invalid or unclear ID image. Please take a clearer photo of your $idType"
                                        }

                                        Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()
                                        onValidationError?.invoke(errorMessage)
                                    }
                                }
                            }
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            isValidating = false
                            Toast.makeText(
                                context,
                                "Validation error. Please try again.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
            } else {
                // For Back ID or Permit, no validation needed
                isValidating = false
                onImageSelected(uri)
            }
        }
    }

    val galleryPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) galleryLauncher.launch("image/*")
        else Toast.makeText(context, "Permission denied", Toast.LENGTH_SHORT).show()
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            tempUri.value = createImageUri(context)
            tempUri.value?.let { cameraLauncher.launch(it) }
        } else {
            Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 5.dp)
    ) {
        Text(
            text = label,
            color = ToLoanColors.textGray,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.LightGray, RoundedCornerShape(10.dp))
                .clickable(enabled = !isValidating) { showBottomSheet = true },
            contentAlignment = Alignment.Center
        ) {
            when {
                isValidating -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator(
                            color = ToLoanColors.primaryBlue,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Validating ID...",
                            color = ToLoanColors.textGray,
                            fontSize = 14.sp
                        )
                    }
                }
                imageUri == null -> {
                    Text(
                        text = "Tap to upload $label",
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                }
                else -> {
                    AsyncImage(
                        model = imageUri,
                        contentDescription = label,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }

        // Show hint for Front ID validation
        if (label.contains("Front", ignoreCase = true) && !idType.isNullOrBlank()) {
            Text(
                text = "⚠️ Make sure all text on your $idType is clear and readable",
                color = ToLoanColors.textGray,
                fontSize = 12.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }

    if (showBottomSheet) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState,
            containerColor = ToLoanColors.white
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text(
                    text = "Choose an option",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = ToLoanColors.black,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            showBottomSheet = false
                            val permission =
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
                                    Manifest.permission.READ_MEDIA_IMAGES
                                else Manifest.permission.READ_EXTERNAL_STORAGE
                            galleryPermissionLauncher.launch(permission)
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_gallery),
                        contentDescription = "Gallery",
                        tint = ToLoanColors.primaryBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Choose from Gallery", fontSize = 16.sp, color = ToLoanColors.black)
                }

                Divider(color = ToLoanColors.textGray.copy(alpha = 0.3f))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            showBottomSheet = false
                            tempUri.value = createImageUri(context)
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_camera),
                        contentDescription = "Camera",
                        tint = ToLoanColors.primaryBlue,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Take a Photo", fontSize = 16.sp, color = ToLoanColors.black)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
fun createImageUri(context: Context): Uri? {
    val contentValues = ContentValues().apply {
        put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        put(MediaStore.Images.Media.DISPLAY_NAME, "IMG_${System.currentTimeMillis()}.jpg")
    }
    return context.contentResolver.insert(
        MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
        contentValues
    )
}


