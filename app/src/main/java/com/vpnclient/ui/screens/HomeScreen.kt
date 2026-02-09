package com.vpnclient.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vpnclient.ui.components.ServerCard
import com.vpnclient.ui.theme.AppTheme

@Composable
fun HomeScreen() {
    AppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("VPN Client") },
                    backgroundColor = MaterialTheme.colors.primary
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Text("Welcome to the VPN Client", style = MaterialTheme.typography.h5)
                Spacer(modifier = Modifier.height(16.dp))
                ServerCard()
                // Additional UI components can be added here
            }
        }
    }
}