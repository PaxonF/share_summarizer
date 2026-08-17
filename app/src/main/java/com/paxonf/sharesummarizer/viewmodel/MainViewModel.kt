package com.paxonf.sharesummarizer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.paxonf.sharesummarizer.data.AppPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainUiState(
    val isReady: Boolean = false,
    val hasCompletedOnboarding: Boolean = false
)

class MainViewModel(private val appPreferences: AppPreferences) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = MainUiState(
                isReady = true,
                hasCompletedOnboarding = appPreferences.hasCompletedOnboarding
            )
        }
    }
}