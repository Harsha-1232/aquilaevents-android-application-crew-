package com.example.promotr.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.promotr.util.LocationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LocationViewModel(private val locationHelper: LocationHelper) : ViewModel() {
    private val _currentLocation = MutableStateFlow("Fetching location...")
    val currentLocation: StateFlow<String> = _currentLocation.asStateFlow()

    fun updateLocation() {
        viewModelScope.launch {
            val location = locationHelper.getCurrentLocationName()
            _currentLocation.value = location ?: "Location unavailable"
        }
    }
}
