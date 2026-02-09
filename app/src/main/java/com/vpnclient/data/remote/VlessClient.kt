package com.vpnclient.data.remote

import android.util.Log
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class VlessClient(private val serverAddress: String, private val port: Int) {

    private val client = OkHttpClient()

    fun connect(): Boolean {
        return try {
            val request = Request.Builder()
                .url("http://$serverAddress:$port")
                .build()

            val response: Response = client.newCall(request).execute()
            response.isSuccessful
        } catch (e: IOException) {
            Log.e("VlessClient", "Connection failed: ${e.message}")
            false
        }
    }

    fun ping(): Long {
        val startTime = System.currentTimeMillis()
        connect()
        return System.currentTimeMillis() - startTime
    }
}