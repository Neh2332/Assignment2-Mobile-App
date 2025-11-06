package com.example.sofe_4640u_assignment2.db

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import com.example.sofe_4640u_assignment2.model.Location

/**
 * This class acts as a data source for the locations, providing methods to interact with the database.
 * It handles all the CRUD (Create, Read, Update, Delete) operations for the locations.
 */
class LocationDataSource(context: Context) {

    private val dbHelper: DBHelper = DBHelper(context)
    private val database: SQLiteDatabase = dbHelper.writableDatabase

    /**
     * Adds a new location to the database.
     * @param location The location to add.
     * @return The ID of the newly inserted location, or -1 if an error occurred.
     */
    fun addLocation(location: Location): Long {
        val values = ContentValues()
        values.put(DBHelper.COLUMN_ADDRESS, location.address)
        values.put(DBHelper.COLUMN_LATITUDE, location.latitude)
        values.put(DBHelper.COLUMN_LONGITUDE, location.longitude)
        return database.insert(DBHelper.TABLE_NAME, null, values)
    }

    /**
     * Retrieves all locations from the database.
     * @return A list of all locations.
     */
    fun getAllLocations(): List<Location> {
        val locations = mutableListOf<Location>()
        val cursor: Cursor = database.query(DBHelper.TABLE_NAME, null, null, null, null, null, null)
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            val location = cursorToLocation(cursor)
            locations.add(location)
            cursor.moveToNext()
        }
        cursor.close()
        return locations
    }

    /**
     * Retrieves a specific location from the database by its address.
     * @param address The address of the location to retrieve.
     * @return The location object, or null if not found.
     */
    fun getLocation(address: String): Location? {
        val cursor: Cursor = database.query(
            DBHelper.TABLE_NAME, null, "${DBHelper.COLUMN_ADDRESS} = ?",
            arrayOf(address), null, null, null
        )
        cursor.moveToFirst()
        if (cursor.isAfterLast) {
            cursor.close()
            return null
        }
        val location = cursorToLocation(cursor)
        cursor.close()
        return location
    }

    /**
     * Updates an existing location in the database.
     * @param location The location to update.
     * @return The number of rows affected.
     */
    fun updateLocation(location: Location): Int {
        val values = ContentValues()
        values.put(DBHelper.COLUMN_ADDRESS, location.address)
        values.put(DBHelper.COLUMN_LATITUDE, location.latitude)
        values.put(DBHelper.COLUMN_LONGITUDE, location.longitude)
        return database.update(
            DBHelper.TABLE_NAME, values, "${DBHelper.COLUMN_ID} = ?",
            arrayOf(location.id.toString())
        )
    }

    /**
     * Deletes a location from the database.
     * @param location The location to delete.
     * @return The number of rows affected.
     */
    fun deleteLocation(location: Location): Int {
        return database.delete(DBHelper.TABLE_NAME, "${DBHelper.COLUMN_ID} = ?", arrayOf(location.id.toString()))
    }

    /**
     * Converts a cursor to a Location object.
     * @param cursor The cursor to convert.
     * @return The Location object.
     */
    private fun cursorToLocation(cursor: Cursor): Location {
        return Location(
            cursor.getLong(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID)),
            cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ADDRESS)),
            cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LATITUDE)),
            cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_LONGITUDE))
        )
    }
}