package com.agrilink.app.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.agrilink.app.databinding.ActivityMapBinding
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.agrilink.app.R

/**
 * MapActivity displays a tractor or farm location on Google Maps.
 * Receives latitude, longitude, and a title via Intent extras.
 */
class MapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityMapBinding
    private var latitude = 0.0
    private var longitude = 0.0
    private var title = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get location data from intent
        latitude = intent.getDoubleExtra("latitude", -1.286389)   // Default: Nairobi
        longitude = intent.getDoubleExtra("longitude", 36.817223)
        title = intent.getStringExtra("title") ?: "Location"

        binding.toolbar.title = title
        binding.toolbar.setNavigationOnClickListener { finish() }

        // Initialize the map fragment
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    /**
     * Called when the Google Map is ready to use.
     * Adds a marker at the specified coordinates.
     */
    override fun onMapReady(googleMap: GoogleMap) {
        val location = LatLng(latitude, longitude)

        // Add a marker at the tractor/farm location
        googleMap.addMarker(
            MarkerOptions()
                .position(location)
                .title(title)
        )

        // Zoom to the location
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(location, 14f))

        // Enable zoom controls
        googleMap.uiSettings.isZoomControlsEnabled = true
        googleMap.uiSettings.isMapToolbarEnabled = true
    }
}
