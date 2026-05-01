package com.roadrescue.app.ui.viewmodel

// ============================================================
//  LocationViewModel.kt
//  Place in: app/src/main/java/com/roadrescue/app/ui/viewmodel/
// ============================================================

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.roadrescue.app.data.LocationManager
import com.roadrescue.app.data.UserLocation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ── GPS State ─────────────────────────────────────────────────
sealed class LocationState {
    object Idle        : LocationState()
    object Loading     : LocationState()
    data class Success(val location: UserLocation) : LocationState()
    data class Error(val message: String)          : LocationState()
    object PermissionDenied                        : LocationState()
}

class LocationViewModel(application: Application) : AndroidViewModel(application) {

    private val locationManager = LocationManager(application)

    private val _locationState = MutableStateFlow<LocationState>(LocationState.Idle)
    val locationState: StateFlow<LocationState> = _locationState.asStateFlow()

    // Expose the actual location separately for easy access
    private val _currentLocation = MutableStateFlow<UserLocation?>(null)
    val currentLocation: StateFlow<UserLocation?> = _currentLocation.asStateFlow()

    // ── Fetch real GPS location ────────────────────────────────
    fun fetchLocation() {

        // Check permission first
        if (!locationManager.hasLocationPermission()) {
            _locationState.value = LocationState.PermissionDenied
            return
        }

        viewModelScope.launch {
            _locationState.value = LocationState.Loading

            locationManager.getCurrentLocation()
                .onSuccess { location ->
                    _currentLocation.value = location
                    _locationState.value   = LocationState.Success(location)
                }
                .onFailure { error ->
                    _locationState.value = LocationState.Error(
                        error.message ?: "Failed to get GPS location. Please enable location services."
                    )
                }
        }
    }

    // ── Start continuous tracking ──────────────────────────────
    fun startTracking() {
        if (!locationManager.hasLocationPermission()) {
            _locationState.value = LocationState.PermissionDenied
            return
        }
        viewModelScope.launch {
            locationManager.getLocationUpdates(intervalMs = 5000L)
                .collect { location ->
                    _currentLocation.value = location
                    _locationState.value   = LocationState.Success(location)
                }
        }
    }

    // ── Get distance from current location to a shop ───────────
    fun distanceTo(shopLat: Double, shopLng: Double): Double? {
        val loc = _currentLocation.value ?: return null
        return locationManager.distanceBetween(
            loc.latitude, loc.longitude, shopLat, shopLng
        )
    }

    fun hasPermission() = locationManager.hasLocationPermission()
}
