package com.example.toloanlender.data.impl

import android.content.Context
import android.util.Log
import com.example.toloanlender.data.dto.RegisterData
import com.example.toloanlender.domain.models.RegisterDataInput
import com.example.toloanlender.domain.repository.AuthRepository
import com.example.toloanlender.domain.repository.CloudinaryRepository
import com.google.firebase.auth.ActionCodeSettings
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class AuthRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val cloudinaryRepository: CloudinaryRepository,
    private val database : FirebaseDatabase,
) : AuthRepository {

    private val TAG = "AuthRepositoryImpl"
    private val db = database.getReference("Users")

    override suspend fun registerLender(email: String, password: String): Result<Unit> {
        Log.d(TAG, "Starting registerLender with email: $email")
        return try {
            suspendCoroutine { continuation ->
                firebaseAuth.createUserWithEmailAndPassword(email, password)
                    .addOnSuccessListener {
                        val user = it.user
                        if (user != null) {
                            Log.d(TAG, "Registration successful for UID: ${user.uid}")
                            continuation.resume(Result.success(Unit))
                        } else {
                            Log.e(TAG, "User is null")
                            continuation.resume(Result.failure(Exception("User is null")))
                        }
                    }
            }
        }catch (e: Exception){
            Log.e(TAG, "Registration failed", e)
            Result.failure(e)
        }
    }

    override suspend fun verifyRegistration(registerData: RegisterDataInput, context: Context): Result<Unit> {
        Log.d(TAG, "Starting verifyRegistration for user: ${firebaseAuth.currentUser?.uid}")
        return try {
            val uid = firebaseAuth.currentUser?.uid
                ?: throw Exception("User not logged in")
            Log.d(TAG, "Current UID: $uid")

            val cacheEmail = firebaseAuth.currentUser?.email
            Log.d(TAG, "Cached email: $cacheEmail")

            val frontId = registerData.frontId.let { cloudinaryRepository.uploadImageToCloudinary(it, context) } ?: ""
            Log.d(TAG, "Front ID uploaded: $frontId")
            val backId = registerData.backId.let { cloudinaryRepository.uploadImageToCloudinary(it, context) } ?: ""
            Log.d(TAG, "Back ID uploaded: $backId")
            val permit = registerData.permitImage.let { cloudinaryRepository.uploadImageToCloudinary(it, context) }
            Log.d(TAG, "Permit uploaded: $permit")

            val useRef = db.child(uid)

            val lenderData = RegisterData(
                role = registerData.role,
                email = cacheEmail!!,
                firstName = registerData.firstName,
                middleName = registerData.middleName,
                lastName = registerData.lastName,
                birthDate = registerData.birthDate,
                age = registerData.age,
                address = registerData.address,
                contactNumber = registerData.contactNumber,
                frontId = frontId,
                backId = backId,
                idType = registerData.idType,
                permitUrl = permit
            )

            suspendCoroutine { continuation ->
                useRef.setValue(lenderData)
                    .addOnSuccessListener {
                        Log.d(TAG, "User data uploaded successfully")
                        continuation.resume(Result.success(Unit))
                    }
                    .addOnFailureListener {
                        Log.e(TAG, "Error uploading user data", it)
                    }
            }
        } catch (e: Exception) {
            Log.e(TAG, "verifyRegistration failed", e)
            Result.failure(e)
        }
    }

    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            suspendCoroutine { continuation ->
                firebaseAuth.signInWithEmailAndPassword(email, password)
                    .addOnSuccessListener {
                        val user = it.user
                        if (user != null) {
                            Log.d(TAG, "Login successful for UID: ${user.email}")
                            continuation.resume(Result.success(Unit))
                        } else {
                            Log.e(TAG, "User is null")
                            continuation.resume(Result.failure(Exception("User is null")))
                        }
                    }
                    .addOnFailureListener {
                        Log.e(TAG, "Login failed", it)
                        continuation.resumeWith(Result.failure(it))
                    }
            }
        }catch (e: Exception){
            Log.e(TAG, "Login failed", e)
            Result.failure(e)
        }
    }

    override fun logout(): Result<Unit> {
        Log.d(TAG, "Starting logout")
        return try {
            firebaseAuth.signOut()
            Log.d(TAG, "Logout successful")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "Logout failed", e)
            Result.failure(e)
        }
    }

    override fun getLenderData(): Flow<RegisterData?> = callbackFlow {
        Log.d(TAG, "Starting getLenderData")

        val uid = firebaseAuth.currentUser?.uid
        if (uid.isNullOrEmpty()) {
            Log.d(TAG, "No user logged in")
            trySend(null)  // Emit null to indicate no user
            close()
            return@callbackFlow
        }

        val useRef = db.child(uid)
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val lenderData = snapshot.getValue(RegisterData::class.java)
                if (lenderData != null) {
                    Log.d(TAG, "Lender data received: $lenderData")
                } else {
                    Log.d(TAG, "Lender data is null")
                }
                trySend(lenderData)
            }

            override fun onCancelled(error: com.google.firebase.database.DatabaseError) {
                Log.e(TAG, "Error getting lender data", error.toException())
                close(error.toException())
            }
        }

        useRef.addValueEventListener(listener)

        awaitClose {
            Log.d(TAG, "Closing lender data listener")
            useRef.removeEventListener(listener)
        }
    }

    override suspend fun verifyEmail(): Result<Unit> {
        Log.d(TAG, "Starting verifyEmail")
        return try {
            val user = firebaseAuth.currentUser
                ?: return Result.failure(Exception("User not logged in"))
            Log.d(TAG, "Current user UID: ${user.uid}")

            val actionCodeSettings = ActionCodeSettings.newBuilder()
                .setUrl("https://toloansuperadmin.web.app/verify.html")
                .setHandleCodeInApp(true)
                .setAndroidPackageName(
                    "com.example.toloanlender",
                    true,
                    null
                )
                .build()

            user.sendEmailVerification(actionCodeSettings).await()
            Log.d(TAG, "Email verification sent to: ${user.email}")

            Result.success(Unit)
        } catch (e: Exception) {
            Log.e(TAG, "verifyEmail failed", e)
            Result.failure(e)
        }
    }

    override fun isEmailVerified(): Boolean {
        val user = firebaseAuth.currentUser
        user?.reload()
        return user?.isEmailVerified ?: false
    }

    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            suspendCoroutine { continuation ->
                firebaseAuth.sendPasswordResetEmail(email)
                    .addOnSuccessListener {
                        Log.d(TAG, "Password reset email sent to: $email")
                        continuation.resume(Result.success(Unit))
                    }
                    .addOnFailureListener {
                        Log.e(TAG, "Error sending password reset email", it)
                        continuation.resumeWith(Result.failure(it))
                    }
            }
        }catch (e: Exception){
            Log.e(TAG, "Error sending password reset email", e)
            Result.failure(e)
        }
    }
}
