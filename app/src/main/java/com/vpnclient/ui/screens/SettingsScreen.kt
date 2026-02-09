package com.vpnclient.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vpnclient.ui.theme.Typography

@Composable
fun SettingsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", style = Typography.h6) },
                backgroundColor = MaterialTheme.colors.primary
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top
        ) {
            Text("Preferences", style = Typography.h6)
            Spacer(modifier = Modifier.height(16.dp))
            // Add settings options here
            // Example: Switch for notifications, etc.
        }
    }
}