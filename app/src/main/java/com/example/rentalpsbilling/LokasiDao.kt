package com.example.rentalpsbilling

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface LokasiDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(lokasi: LokasiEntity)

    @Query("SELECT * FROM lokasi_table ORDER BY waktu DESC")
    suspend fun getAllLokasi(): List<LokasiEntity>
}
