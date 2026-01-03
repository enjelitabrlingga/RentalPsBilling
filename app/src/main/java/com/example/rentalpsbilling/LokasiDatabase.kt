package com.example.rentalpsbilling

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LokasiEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LokasiDatabase : RoomDatabase() {

    abstract fun lokasiDao(): LokasiDao

    companion object {
        @Volatile
        private var INSTANCE: LokasiDatabase? = null

        fun getDatabase(context: Context): LokasiDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LokasiDatabase::class.java,
                    "lokasi_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
