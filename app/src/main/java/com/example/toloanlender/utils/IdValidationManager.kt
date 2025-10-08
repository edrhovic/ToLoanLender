package com.example.toloanlender.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.tasks.await
import java.io.IOException

object IdValidationManager {
    private val uniqueKeywords = mapOf(
        "Driver's License" to listOf(
            "lto",
            "land transportation office",
            "license no",
            "department of transportation",
            "restrictions",
            "restriction code",
            "dl no",
            "non-professional",
            "professional driver"
        ),
        "UMID" to listOf(
            "umid",
            "unified multi-purpose",
            "unified multi-purpose id",
            "gsis",
            "crn",
            "pagibig"
        ),
        "Passport" to listOf(
            "department of foreign affairs",
            "dfa",
            "passport no",
            "nationality",
            "place of birth",
            "asean",
            "authority"
        ),
        "National ID" to listOf(
            "philsys",
            "philippine national id",
            "pambansang pagkakakilanlan",
            "pagkakakilanlan",
            "philippine national",
            "phil id",
            "pcn",
            "philippine statistics authority",
            "digital id number",
            "republika ng pilipinas"
        ),
        "SSS ID" to listOf(
            "ss no",
            "sss number",
            "employer number",
            "contributions"
        ),
        "Postal ID" to listOf(
            "phlpost",
            "philippine postal corporation",
            "postal id card"
        ),
        "Voter's ID" to listOf(
            "comelec",
            "commission on elections",
            "precinct no",
            "voter's certification"
        ),
        "PRC ID" to listOf(
            "prc",
            "professional regulation commission",
            "license number",
            "registration no"
        )
    )

    suspend fun validateID(context: Context, imageUri: Uri, expectedIdType: String): Boolean {
        return try {
            val bitmap = uriToBitmap(context, imageUri) ?: return false
            val extractedText = extractTextFromImage(bitmap)
            isValidIdType(extractedText, expectedIdType)
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    private fun uriToBitmap(context: Context, uri: Uri): Bitmap? {
        return try {
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                BitmapFactory.decodeStream(inputStream)
            }
        } catch (e: IOException) {
            e.printStackTrace()
            null
        }
    }

    private suspend fun extractTextFromImage(bitmap: Bitmap): String {
        val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        val image = InputImage.fromBitmap(bitmap, 0)

        return try {
            val result = recognizer.process(image).await()
            result.text.lowercase()
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }

    private fun isValidIdType(extractedText: String, expectedIdType: String): Boolean {
        val keywords = uniqueKeywords[expectedIdType] ?: return false

        // Count matches
        val matchCount = keywords.count { keyword ->
            extractedText.contains(keyword.lowercase())
        }

        return matchCount >= 1
    }

    suspend fun detectIdType(context: Context, imageUri: Uri): String? {
        return try {
            val bitmap = uriToBitmap(context, imageUri) ?: return null
            val extractedText = extractTextFromImage(bitmap)

            // Find ID type with most keyword matches
            uniqueKeywords.entries
                .map { (idType, keywords) ->
                    val matchCount = keywords.count { keyword ->
                        extractedText.contains(keyword.lowercase())
                    }
                    idType to matchCount
                }
                .filter { it.second >= 1 }
                .maxByOrNull { it.second }
                ?.first

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun getDetectedText(context: Context, imageUri: Uri): String {
        return try {
            val bitmap = uriToBitmap(context, imageUri) ?: return "Failed to load image"
            extractTextFromImage(bitmap)
        } catch (e: Exception) {
            "Error: ${e.message}"
        }
    }
}