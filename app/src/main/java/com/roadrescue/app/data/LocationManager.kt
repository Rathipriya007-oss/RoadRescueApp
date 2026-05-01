package com.roadrescue.app.data

// ============================================================
//  LocationManager.kt
//  Place in: app/src/main/java/com/roadrescue/app/data/
//  Handles real GPS using FusedLocationProviderClient
// ============================================================

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.os.Looper
import android.util.Log
import androidx.core.content.ContextCompat
import com.google.android.gms.location.*
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import kotlin.coroutines.resume

private const val TAG = "LocationManager"

// ── Data class for location result ───────────────────────────
data class UserLocation(
    val latitude:    Double,
    val longitude:   Double,
    val accuracy:    Float,       // in metres
    val address:     String = "Detecting address...",
    val city:        String = "",
    val state:       String = "",
)

class LocationManager(private val context: Context) {

    private val fusedClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    // ── Check if GPS permission is granted ────────────────────
    fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED ||
                ContextCompat.checkSelfPermission(
                    context, Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
    }

    // ── Get ONE-TIME current location ─────────────────────────
    // Use this when you just need location once (e.g. on screen open)
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Result<UserLocation> =
        suspendCancellableCoroutine { continuation ->

            if (!hasLocationPermission()) {
                continuation.resume(Result.failure(SecurityException("Location permission not granted")))
                return@suspendCancellableCoroutine
            }

            // High accuracy request
            val request = CurrentLocationRequest.Builder()
                .setPriority(Priority.PRIORITY_HIGH_ACCURACY)
                .setMaxUpdateAgeMillis(30_000L)   // accept cached location up to 30 sec old
                .setDurationMillis(10_000L)        // wait up to 10 sec for GPS fix
                .build()

            fusedClient.getCurrentLocation(request, null)
                .addOnSuccessListener { location ->
                    if (location != null) {
                        val address = getAddressFromLocation(location.latitude, location.longitude)
                        continuation.resume(
                            Result.success(
                                UserLocation(
                                    latitude  = location.latitude,
                                    longitude = location.longitude,
                                    accuracy  = location.accuracy,
                                    address   = address.first,
                                    city      = address.second,
                                    state     = address.third
                                )
                            )
                        )
                        Log.d(TAG, "✅ GPS: ${location.latitude}, ${location.longitude} ±${location.accuracy}m")
                    } else {
                        // Location null — fall back to last known location
                        getLastKnownLocation(continuation)
                    }
                }
                .addOnFailureListener { e ->
                    Log.e(TAG, "GPS failed: ${e.message}")
                    continuation.resume(Result.failure(e))
                }
        }

    // ── Fallback: last known location ─────────────────────────
    @SuppressLint("MissingPermission")
    private fun getLastKnownLocation(
        continuation: kotlin.coroutines.Continuation<Result<UserLocation>>
    ) {
        fusedClient.lastLocation
            .addOnSuccessListener { location ->
                if (location != null) {
                    val address = getAddressFromLocation(location.latitude, location.longitude)
                    continuation.resume(
                        Result.success(
                            UserLocation(
                                latitude  = location.latitude,
                                longitude = location.longitude,
                                accuracy  = location.accuracy,
                                address   = address.first,
                                city      = address.second,
                                state     = address.third
                            )
                        )
                    )
                    Log.d(TAG, "✅ Last known GPS: ${location.latitude}, ${location.longitude}")
                } else {
                    continuation.resume(
                        Result.failure(Exception("Unable to get GPS location. Please enable GPS and try again."))
                    )
                }
            }
            .addOnFailureListener { e ->
                continuation.resume(Result.failure(e))
            }
    }

    // ── CONTINUOUS location updates (Flow) ────────────────────
    // Use this for live tracking (e.g. mechanic tracking)
    @SuppressLint("MissingPermission")
    fun getLocationUpdates(intervalMs: Long = 5000L): Flow<UserLocation> = callbackFlow {

        if (!hasLocationPermission()) {
            close(SecurityException("Location permission not granted"))
            return@callbackFlow
        }

        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY, intervalMs
        )
            .setMinUpdateIntervalMillis(intervalMs / 2)
            .setMaxUpdateDelayMillis(intervalMs * 2)
            .build()

        val callback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                result.lastLocation?.let { location ->
                    val address = getAddressFromLocation(location.latitude, location.longitude)
                    trySend(
                        UserLocation(
                            latitude  = location.latitude,
                            longitude = location.longitude,
                            accuracy  = location.accuracy,
                            address   = address.first,
                            city      = address.second,
                            state     = address.third
                        )
                    )
                }
            }
        }

        fusedClient.requestLocationUpdates(
            request, callback, Looper.getMainLooper()
        )

        // Stop updates when Flow is cancelled
        awaitClose {
            fusedClient.removeLocationUpdates(callback)
            Log.d(TAG, "Location updates stopped")
        }
    }

    // ── Convert GPS coordinates → Human readable address ──────
    @Suppress("DEPRECATION")
    private fun getAddressFromLocation(lat: Double, lng: Double): Triple<String, String, String> {
        return try {
            val geocoder  = Geocoder(context, Locale.getDefault())
            val addresses = geocoder.getFromLocation(lat, lng, 1)
            if (!addresses.isNullOrEmpty()) {
                val addr  = addresses[0]
                val street = buildString {
                    if (!addr.subThoroughfare.isNullOrBlank()) append(addr.subThoroughfare + " ")
                    if (!addr.thoroughfare.isNullOrBlank())    append(addr.thoroughfare)
                }
                val city  = addr.locality       ?: addr.subAdminArea ?: ""
                val state = addr.adminArea       ?: ""
                val full  = if (street.isNotBlank()) "$street, $city" else city
                Triple(full.ifBlank { "$lat, $lng" }, city, state)
            } else {
                Triple("$lat, $lng", "", "")
            }
        } catch (e: Exception) {
            Log.w(TAG, "Geocoding failed: ${e.message}")
            Triple("$lat, $lng", "", "")
        }
    }

    // ── Calculate distance between two GPS points (km) ────────
    fun distanceBetween(
        lat1: Double, lng1: Double,
        lat2: Double, lng2: Double
    ): Double {
        val results = FloatArray(1)
        Location.distanceBetween(lat1, lng1, lat2, lng2, results)
        return (results[0] / 1000.0)   // metres → kilometres
    }
}
