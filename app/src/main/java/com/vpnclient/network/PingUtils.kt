package com.vpnclient.network

import java.io.IOException
import java.net.InetAddress
import java.net.UnknownHostException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object PingUtils {

    suspend fun pingServer(serverAddress: String): Long? {
        return withContext(Dispatchers.IO) {
            try {
                val startTime = System.currentTimeMillis()
                val inetAddress = InetAddress.getByName(serverAddress)
                if (inetAddress.isReachable(2000)) {
                    System.currentTimeMillis() - startTime
                } else {
                    null
                }
            } catch (e: UnknownHostException) {
                null
            } catch (e: IOException) {
                null
            }
        }
    }
}