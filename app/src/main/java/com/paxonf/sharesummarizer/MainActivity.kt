package com.paxonf.sharesummarizer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.paxonf.sharesummarizer.data.AppPreferences
import com.paxonf.sharesummarizer.ui.components.AppNavigation
import com.paxonf.sharesummarizer.ui.theme.sumifAITheme
import com.paxonf.sharesummarizer.viewmodel.MainViewModel
import com.paxonf.sharesummarizer.viewmodel.SettingsViewModel

class MainActivity : ComponentActivity() {

    private lateinit var appPreferences: AppPreferences

    private val mainViewModel: MainViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return MainViewModel(appPreferences) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    private val settingsViewModel: SettingsViewModel by viewModels {
        object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return SettingsViewModel(appPreferences, applicationContext) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        appPreferences = AppPreferences(applicationContext)

        WindowCompat.setDecorFitsSystemWindows(window, false)

        splashScreen.setKeepOnScreenCondition {
            !mainViewModel.uiState.value.isReady
        }

        setContent {
            sumifAITheme(dynamicColor = true) {
                val uiState by mainViewModel.uiState.collectAsStateWithLifecycle()
                if (uiState.isReady) {
                    val startDestination = if (uiState.hasCompletedOnboarding) {
                        "home"
                    } else {
                        "onboarding"
                    }
                    AppNavigation(startDestination = startDestination, settingsViewModel = settingsViewModel)
                }
            }
        }
    }
}