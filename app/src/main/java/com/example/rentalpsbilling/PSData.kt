package com.example.rentalpsbilling

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ps_table")
data class PSData(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val bilik: Int,
    val seriPS: String,
    var status: String = "Tersedia",
    var waktuMulai: Long = 0,
    var durasiMenit: Int = 0
) {
    fun getSisaWaktu(): Int {
        if (status != "Sedang Berlangsung") return 0
        val sekarang = System.currentTimeMillis()
        val waktuBerlalu = ((sekarang - waktuMulai) / 60000).toInt()
        val sisa = durasiMenit - waktuBerlalu
        return if (sisa > 0) sisa else 0
    }

    fun getWaktuBermain(): String {
        if (status != "Sedang Berlangsung") return "-"
        val sisa = getSisaWaktu()
        val jam = sisa / 60
        val menit = sisa % 60
        return "${jam}j ${menit}m"
    }
}
