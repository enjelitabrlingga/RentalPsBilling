package com.example.rentalpsbilling

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lokasi_table")
data class LokasiEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val latitude: Double,
    val longitude: Double,
    val waktu: Long
)
