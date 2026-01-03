package com.example.rentalpsbilling

import android.app.Application
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class PSApplication : Application() {

    private val applicationScope = CoroutineScope(SupervisorJob())

    val database by lazy { PSDatabase.getDatabase(this, applicationScope) }
    val repository by lazy { PSRepository(database.psDao()) }
}