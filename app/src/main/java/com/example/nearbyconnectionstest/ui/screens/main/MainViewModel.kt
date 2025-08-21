package com.example.nearbyconnectionstest.ui.screens.main

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class MainViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState

    fun startAdvertising() {
        _uiState.update { it.copy(isAdvertising = true) }
    }

    fun stopAdvertising() {
        _uiState.update { it.copy(isAdvertising = false) }
    }

    fun startDiscovering() {
        _uiState.update { it.copy(isDiscovering = true) }
    }

    fun stopDiscovering() {
        _uiState.update { it.copy(isDiscovering = false) }
    }
}