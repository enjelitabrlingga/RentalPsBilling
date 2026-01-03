package com.example.rentalpsbilling

import kotlinx.coroutines.flow.Flow

class PSRepository(private val psDao: PSAO) {

    val allPS: Flow<List<PSData>> = psDao.getAllPS()

    suspend fun insert(ps: PSData) {
        psDao.insertPS(ps)
    }

    suspend fun update(ps: PSData) {
        psDao.updatePS(ps)
    }

    suspend fun delete(ps: PSData) {
        psDao.deletePS(ps)
    }

    suspend fun isBilikExist(bilik: Int): Boolean {
        return psDao.isBilikExist(bilik) > 0
    }
}
