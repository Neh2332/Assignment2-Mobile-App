package com.example.sofe_4640u_assignment2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.sofe_4640u_assignment2.db.LocationDataSource
import com.example.sofe_4640u_assignment2.model.Location

/**
 * This activity is responsible for adding, updating, and deleting locations.
 * It is launched from the MainActivity and receives location data through an Intent.
 */
class EditLocationActivity : AppCompatActivity() {

    private lateinit var etAddress: EditText
    private lateinit var etLatitude: EditText
    private lateinit var etLongitude: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button

    private lateinit var dataSource: LocationDataSource

    /**
     * Initializes the activity, sets up the UI elements, and populates the fields
     * with the location data received from the MainActivity.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_location)

        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        etAddress = findViewById(R.id.etAddress)
        etLatitude = findViewById(R.id.etLatitude)
        etLongitude = findViewById(R.id.etLongitude)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)

        dataSource = LocationDataSource(this)

        // Get the location data from the Intent
        val address = intent.getStringExtra("address")
        val latitude = intent.getDoubleExtra("latitude", 0.0)
        val longitude = intent.getDoubleExtra("longitude", 0.0)

        // Populate the fields with the received data
        etAddress.setText(address)
        etLatitude.setText(latitude.toString())
        etLongitude.setText(longitude.toString())

        // Set up click listeners for the buttons
        btnAdd.setOnClickListener { addLocation() }
        btnUpdate.setOnClickListener { updateLocation() }
        btnDelete.setOnClickListener { deleteLocation() }

        // Enable the back button in the action bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    /**
     * Adds a new location to the database.
     */
    private fun addLocation() {
        val address = etAddress.text.toString()
        val latitude = etLatitude.text.toString().toDoubleOrNull()
        val longitude = etLongitude.text.toString().toDoubleOrNull()

        if (address.isNotEmpty() && latitude != null && longitude != null) {
            val location = Location(0, address, latitude, longitude)
            val id = dataSource.addLocation(location)
            if (id != -1L) {
                Toast.makeText(this, "Location added with id: $id", Toast.LENGTH_SHORT).show()
                finish() // Go back to the MainActivity
            } else {
                Toast.makeText(this, "Error adding location", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Updates an existing location in the database.
     */
    private fun updateLocation() {
        val address = etAddress.text.toString()
        val latitude = etLatitude.text.toString().toDoubleOrNull()
        val longitude = etLongitude.text.toString().toDoubleOrNull()

        if (address.isNotEmpty() && latitude != null && longitude != null) {
            val location = dataSource.getLocation(address)
            if (location != null) {
                val updatedLocation = Location(location.id, address, latitude, longitude)
                val rowsAffected = dataSource.updateLocation(updatedLocation)
                if (rowsAffected > 0) {
                    Toast.makeText(this, "Location updated", Toast.LENGTH_SHORT).show()
                    finish() // Go back to the MainActivity
                } else {
                    Toast.makeText(this, "Error updating location", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Location not found", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Deletes a location from the database.
     */
    private fun deleteLocation() {
        val address = etAddress.text.toString()
        if (address.isNotEmpty()) {
            val location = dataSource.getLocation(address)
            if (location != null) {
                val rowsAffected = dataSource.deleteLocation(location)
                if (rowsAffected > 0) {
                    Toast.makeText(this, "Location deleted", Toast.LENGTH_SHORT).show()
                    finish() // Go back to the MainActivity
                } else {
                    Toast.makeText(this, "Error deleting location", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Location not found", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Please enter an address", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Handles the back button press in the action bar.
     */
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
