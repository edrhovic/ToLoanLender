package com.example.gptchat

import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException

class GPTService(private val apiKey: String) {

    private val client = OkHttpClient()

    fun sendMessage(prompt: String, callback: (String) -> Unit) {
        val json = JSONObject().apply {
            put("model", "gpt-5")
            put(
                "messages", listOf(
                    JSONObject().put("role", "user").put("content", prompt)
                )
            )
        }

        val requestBody = RequestBody.create(
            "application/json".toMediaTypeOrNull(),
            json.toString()
        )

        val request = Request.Builder()
            .url("https://api.openai.com/v1/chat/completions")
            .addHeader("Authorization", "Bearer $apiKey")
            .post(requestBody)
            .build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                callback("Error: ${e.message}")
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body?.string()
                val jsonResponse = JSONObject(body ?: "{}")
                val reply = jsonResponse
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content")
                callback(reply)
            }
        })
    }
}