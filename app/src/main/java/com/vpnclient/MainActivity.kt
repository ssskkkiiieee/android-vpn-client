package com.vpnclient

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.vpnclient.ui.theme.VpnClientTheme
import com.vpnclient.ui.screens.HomeScreen
import com.vpnclient.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        setContent {
            VpnClientTheme {
                HomeScreen(viewModel)
            }
        }
    }
}