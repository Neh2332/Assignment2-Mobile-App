package com.example.sofe_4640u_assignment2

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.sofe_4640u_assignment2.db.DataSeeder
import com.example.sofe_4640u_assignment2.db.LocationDataSource
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.MapView
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions

/**
 * The main screen of the app, responsible for displaying the map, handling location searches,
 * and initiating the process of adding new locations.
 */
class MainActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var etAddress: AutoCompleteTextView
    private lateinit var btnSearch: Button
    private lateinit var btnAddByPin: Button
    private lateinit var btnCancelPinMode: Button
    private lateinit var tvResult: TextView
    private lateinit var mapView: MapView
    private lateinit var btnAddOrUpdate: Button

    private lateinit var dataSource: LocationDataSource
    private var googleMap: GoogleMap? = null
    private var currentLatitude: Double = 0.0
    private var currentLongitude: Double = 0.0

    /**
     * Initializes the activity, sets up the UI elements, and configures the map.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etAddress = findViewById(R.id.etAddress)
        btnSearch = findViewById(R.id.btnSearch)
        btnAddByPin = findViewById(R.id.btnAddByPin)
        btnCancelPinMode = findViewById(R.id.btnCancelPinMode)
        tvResult = findViewById(R.id.tvResult)
        mapView = findViewById(R.id.mapView)
        btnAddOrUpdate = findViewById(R.id.btnAddOrUpdate)

        // Initialize the database and seed it with initial data
        dataSource = LocationDataSource(this)
        DataSeeder(this).seedData()

        // Set up the autocomplete for the address search bar
        val allLocations = dataSource.getAllLocations()
        val allAddresses = allLocations.map { it.address }
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, allAddresses)
        etAddress.setAdapter(adapter)

        // Initialize the map
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync(this)

        // Set up click listeners for the buttons
        btnSearch.setOnClickListener { searchLocation() }
        btnAddOrUpdate.setOnClickListener { openEditActivity() }

        // Activates pin mode, allowing the user to select a location by tapping on the map
        btnAddByPin.setOnClickListener {
            Toast.makeText(this, "Tap on the map to add a location", Toast.LENGTH_SHORT).show()
            btnCancelPinMode.visibility = View.VISIBLE
            googleMap?.setOnMapClickListener {
                googleMap?.clear()
                googleMap?.addMarker(MarkerOptions().position(it))
                currentLatitude = it.latitude
                currentLongitude = it.longitude
                etAddress.setText("")
                btnAddOrUpdate.text = getString(R.string.name_this_location_button_text)
                btnAddOrUpdate.visibility = View.VISIBLE
            }
        }

        // Deactivates pin mode
        btnCancelPinMode.setOnClickListener {
            googleMap?.setOnMapClickListener(null)
            googleMap?.clear()
            btnCancelPinMode.visibility = View.GONE
            btnAddOrUpdate.visibility = View.GONE
        }
    }

    /**
     * Called when the map is ready to be used.
     */
    override fun onMapReady(map: GoogleMap) {
        googleMap = map
    }

    /**
     * Searches for a location based on the address entered in the search bar.
     * If the location is found, it is displayed on the map.
     */
    private fun searchLocation() {
        val address = etAddress.text.toString()
        if (address.isNotEmpty()) {
            val location = dataSource.getLocation(address)
            if (location != null) {
                tvResult.text = "Latitude: ${location.latitude}, Longitude: ${location.longitude}"
                val latLng = LatLng(location.latitude, location.longitude)
                googleMap?.clear()
                googleMap?.addMarker(MarkerOptions().position(latLng).title(location.address))
                googleMap?.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 15f))
                currentLatitude = location.latitude
                currentLongitude = location.longitude
                btnAddOrUpdate.visibility = View.VISIBLE
                googleMap?.setOnMapClickListener(null)
            } else {
                tvResult.text = "Location not found"
                btnAddOrUpdate.visibility = View.GONE
            }
        } else {
            Toast.makeText(this, "Please enter an address", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Opens the EditLocationActivity to add or update a location.
     */
    private fun openEditActivity() {
        val intent = Intent(this, EditLocationActivity::class.java)
        intent.putExtra("address", etAddress.text.toString())
        intent.putExtra("latitude", currentLatitude)
        intent.putExtra("longitude", currentLongitude)
        startActivity(intent)
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onStart() {
        super.onStart()
        mapView.onStart()
    }

    override fun onStop() {
        super.onStop()
        mapView.onStop()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }
}
