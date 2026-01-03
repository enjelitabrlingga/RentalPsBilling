package com.example.rentalpsbilling

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Database(entities = [PSData::class], version = 1, exportSchema = false)
abstract class PSDatabase : RoomDatabase() {

    abstract fun psDao(): PSAO

    companion object {
        @Volatile
        private var INSTANCE: PSDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): PSDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PSDatabase::class.java,
                    "ps_database"
                )
                    .addCallback(PSDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class PSDatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {

            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch {
                        populateDatabase(database.psDao())
                    }
                }
            }

            suspend fun populateDatabase(psDao: PSAO) {
                // Insert 5 PS awal
//                psDao.insertPS(PSData(bilik = 1, seriPS = "PS 4"))
//                psDao.insertPS(PSData(bilik = 2, seriPS = "PS 4"))
//                psDao.insertPS(PSData(bilik = 3, seriPS = "PS 5"))
//                psDao.insertPS(PSData(bilik = 4, seriPS = "PS 4"))
//                psDao.insertPS(PSData(bilik = 5, seriPS = "PS 5"))
            }
        }
    }
}
