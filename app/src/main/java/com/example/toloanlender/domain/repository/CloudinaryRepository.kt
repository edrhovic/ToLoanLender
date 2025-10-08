package com.example.toloanlender.domain.repository

import android.content.Context
import android.net.Uri

interface CloudinaryRepository {

    suspend fun uploadImageToCloudinary(imageUri: Uri, context: Context): String?

}