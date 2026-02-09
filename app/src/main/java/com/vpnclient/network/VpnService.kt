package com.vpnclient.network

import android.app.PendingIntent
import android.content.Intent
import android.net.VpnService
import android.os.ParcelFileDescriptor
import com.vpnclient.data.remote.VlessClient
import com.vpnclient.security.Encryption
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.IOException

class VpnService : VpnService() {

    private var vpnInterface: ParcelFileDescriptor? = null
    private lateinit var vlessClient: VlessClient

    override fun onCreate() {
        super.onCreate()
        vlessClient = VlessClient()
    }

    override fun onDestroy() {
        super.onDestroy()
        stopVpn()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val pendingIntent = PendingIntent.getActivity(this, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT)
        startForeground(1, createNotification(pendingIntent))
        startVpn()
        return START_STICKY
    }

    private fun startVpn() {
        val builder = Builder()
        builder.setSession("VPN Client")
            .addAddress("10.0.0.2", 24)
            .addRoute("0.0.0.0", 0)

        try {
            vpnInterface = builder.establish()
            vlessClient.connect(vpnInterface!!)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    private fun stopVpn() {
        try {
            vpnInterface?.close()
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    private fun createNotification(pendingIntent: PendingIntent) {
        // Create and return a notification for the VPN service
    }
}