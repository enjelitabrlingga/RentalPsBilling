package com.example.rentalpsbilling

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class TambahPSActivity : AppCompatActivity() {

    private lateinit var repository: PSRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_ps)

        repository = (application as PSApplication).repository

        val etSeriPS = findViewById<EditText>(R.id.etSeriPS)
        val etBilik = findViewById<EditText>(R.id.etBilik)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val seriPS = etSeriPS.text.toString().trim()
            val bilikStr = etBilik.text.toString().trim()

            if (seriPS.isEmpty()) {
                Toast.makeText(this, "Seri PS tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val bilik = bilikStr.toIntOrNull()
            if (bilik == null || bilik <= 0) {
                Toast.makeText(this, "Nomor bilik tidak valid", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                // Cek apakah bilik sudah ada
                val sudahAda = repository.isBilikExist(bilik)
                if (sudahAda) {
                    Toast.makeText(this@TambahPSActivity, "Bilik $bilik sudah ada", Toast.LENGTH_SHORT).show()
                    return@launch
                }

                val newPS = PSData(bilik = bilik, seriPS = seriPS)
                repository.insert(newPS)

                Toast.makeText(this@TambahPSActivity, "PS berhasil ditambahkan", Toast.LENGTH_SHORT).show()

                etSeriPS.text.clear()
                etBilik.text.clear()
                finish()
            }
        }
    }
}