package com.vpnclient.data.model

data class Server(
    val address: String,
    val port: Int,
    val pingTime: Long,
    val isOnline: Boolean
) {
    fun getPingStatus(): String {
        return if (isOnline) {
            "Online - Ping: $pingTime ms"
        } else {
            "Offline"
        }
    }
}