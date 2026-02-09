package com.vpnclient.data.model

data class Connection(
    val id: String,
    val serverId: String,
    var status: ConnectionStatus,
    var error: String? = null,
    var startTime: Long = System.currentTimeMillis(),
    var endTime: Long? = null
)

enum class ConnectionStatus {
    CONNECTING,
    CONNECTED,
    DISCONNECTED,
    ERROR
}