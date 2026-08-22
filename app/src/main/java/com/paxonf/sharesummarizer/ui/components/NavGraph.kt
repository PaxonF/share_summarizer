package com.paxonf.sharesummarizer.ui.components

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.paxonf.sharesummarizer.viewmodel.SettingsViewModel

@Composable
fun AppNavigation(startDestination: String, settingsViewModel: SettingsViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = startDestination) {
        /* Onboarding disabled for now
        composable("onboarding") {
            OnboardingScreen {
                settingsViewModel.saveHasCompletedOnboarding(true)
                navController.navigate("home") {
                    popUpTo("onboarding") { inclusive = true }
                }
            }
        }
        */
        composable("home") {
            AppSettingsScreen(settingsViewModel = settingsViewModel)
        }
    }
}