package com.poteuxx.guiandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.poteuxx.guiandroid.data.AppRepository
import com.poteuxx.guiandroid.data.SettingsRepository
import com.poteuxx.guiandroid.ui.home.HomeScreen
import com.poteuxx.guiandroid.ui.home.HomeViewModel
import com.poteuxx.guiandroid.ui.theme.GuiAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge() // This is built-in for modern activities
        super.onCreate(savedInstanceState)
        
        val repository = AppRepository(applicationContext)
        val settingsRepository = SettingsRepository(applicationContext)
        val viewModelFactory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return HomeViewModel(repository, settingsRepository) as T
            }
        }
        val viewModel = ViewModelProvider(this, viewModelFactory)[HomeViewModel::class.java]

        setContent {
            val preferences by viewModel.userPreferences.collectAsState()
            
            GuiAndroidTheme(
                dynamicColor = preferences.useDynamicColor,
                customPrimary = Color(preferences.accentColor),
                backgroundOpacity = preferences.backgroundOpacity
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen(viewModel)
                }
            }
        }
    }
}
