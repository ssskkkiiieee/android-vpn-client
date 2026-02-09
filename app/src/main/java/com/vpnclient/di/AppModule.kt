package com.vpnclient.di

import org.koin.dsl.module
import com.vpnclient.data.local.PreferencesManager
import com.vpnclient.data.local.Database
import com.vpnclient.data.remote.VlessClient
import com.vpnclient.data.remote.SubscriptionManager
import com.vpnclient.ui.viewmodel.MainViewModel

val appModule = module {
    single { PreferencesManager(get()) }
    single { Database(get()) }
    single { VlessClient(get()) }
    single { SubscriptionManager(get()) }
    viewModel { MainViewModel(get(), get()) }
}