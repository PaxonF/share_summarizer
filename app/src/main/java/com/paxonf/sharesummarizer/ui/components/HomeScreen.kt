package com.paxonf.sharesummarizer.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.paxonf.sharesummarizer.viewmodel.SettingsViewModel

@Composable
fun HomeScreen(settingsViewModel: SettingsViewModel) {
    // For now, the home screen will just be the settings screen.
    AppSettingsScreen(settingsViewModel = settingsViewModel)
}