package com.vpnclient.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vpnclient.data.model.Server
import com.vpnclient.ui.components.ServerCard
import com.vpnclient.ui.components.PingIndicator

@Composable
fun ServerListScreen(servers: List<Server>, onServerSelected: (Server) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Available Servers") },
                backgroundColor = MaterialTheme.colorScheme.primary
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (servers.isEmpty()) {
                Text("No servers available", style = MaterialTheme.typography.bodyLarge)
            } else {
                servers.forEach { server ->
                    ServerCard(
                        server = server,
                        onClick = { onServerSelected(server) }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}