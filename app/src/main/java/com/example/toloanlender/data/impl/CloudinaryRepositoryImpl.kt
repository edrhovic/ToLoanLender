package com.example.toloanlender.data.impl

import com.cloudinary.Cloudinary
import com.example.toloanlender.domain.repository.CloudinaryRepository
import android.content.Context
import android.net.Uri
import com.cloudinary.utils.ObjectUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject


class CloudinaryRepositoryImpl @Inject constructor(
    private val cloudinary: Cloudinary
) : CloudinaryRepository {

    override suspend fun uploadImageToCloudinary(imageUri: Uri, context: Context): String? =
        withContext(Dispatchers.IO) {
            try {
                val inputStream = context.contentResolver.openInputStream(imageUri)
                val file = File(context.cacheDir, "upload_${System.currentTimeMillis()}.jpg")
                file.outputStream().use { inputStream?.copyTo(it) }

                val response = cloudinary.uploader().upload(file, ObjectUtils.emptyMap())
                response["secure_url"] as? String
            } catch (e: Exception) {
                e.printStackTrace()
                null
            }
        }
}