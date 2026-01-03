package com.example.rentalpsbilling

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface PSAO {

    @Query("SELECT * FROM ps_table ORDER BY bilik ASC")
    fun getAllPS(): Flow<List<PSData>>

    @Query("SELECT * FROM ps_table WHERE id = :id")
    suspend fun getPSById(id: Int): PSData?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPS(ps: PSData)

    @Update
    suspend fun updatePS(ps: PSData)

    @Delete
    suspend fun deletePS(ps: PSData)

    @Query("DELETE FROM ps_table")
    suspend fun deleteAllPS()

    @Query("SELECT COUNT(*) FROM ps_table WHERE bilik = :bilik")
    suspend fun isBilikExist(bilik: Int): Int
}