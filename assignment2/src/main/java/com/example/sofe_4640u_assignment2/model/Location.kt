package com.example.sofe_4640u_assignment2.model

/**
 * This data class represents a single location with its properties.
 * It is used as a data model for the locations in the database.
 */
data class Location(val id: Long, val address: String, val latitude: Double, val longitude: Double)