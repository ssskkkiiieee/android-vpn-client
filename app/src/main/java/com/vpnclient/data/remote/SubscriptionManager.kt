package com.vpnclient.data.remote

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONArray
import org.json.JSONObject

class SubscriptionManager(private val httpClient: OkHttpClient) {

    suspend fun fetchSubscriptions(url: String): List<String> {
        return withContext(Dispatchers.IO) {
            val response = getResponse(url)
            parseSubscriptionLinks(response)
        }
    }

    private fun getResponse(url: String): Response {
        val request = Request.Builder()
            .url(url)
            .build()
        return httpClient.newCall(request).execute()
    }

    private fun parseSubscriptionLinks(response: Response): List<String> {
        val links = mutableListOf<String>()
        if (response.isSuccessful) {
            val jsonArray = JSONArray(response.body?.string() ?: "[]")
            for (i in 0 until jsonArray.length()) {
                val jsonObject = jsonArray.getJSONObject(i)
                links.add(jsonObject.getString("link"))
            }
        }
        return links
    }
}