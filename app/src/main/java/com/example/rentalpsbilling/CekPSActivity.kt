package com.example.rentalpsbilling

import android.app.AlertDialog
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class CekPSActivity : AppCompatActivity() {

    private lateinit var adapter: PSAdapter
    private lateinit var repository: PSRepository
    private var currentList = listOf<PSData>()


    private val handler = Handler(Looper.getMainLooper())

    private val updateRunnable = object : Runnable {
        override fun run() {
            adapter.notifyDataSetChanged()
            handler.postDelayed(this, 60_000) // update setiap 1 menit
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cek_ps)

        repository = (application as PSApplication).repository

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = PSAdapter(emptyList()) { position ->
            showDetailDialog(currentList[position])
        }
        recyclerView.adapter = adapter

        // Observe data dari Room (Flow)
        lifecycleScope.launch {
            repository.allPS.collect { psList ->
                currentList = psList
                adapter = PSAdapter(psList) { position ->
                    showDetailDialog(psList[position])
                }
                recyclerView.adapter = adapter
            }
        }


        handler.post(updateRunnable)
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(updateRunnable)
    }

    private fun showDetailDialog(ps: PSData) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Bilik ${ps.bilik} - ${ps.seriPS}")
        builder.setMessage(
            "Status: ${ps.status}\n" +
                    "Sisa Waktu: ${ps.getWaktuBermain()}"
        )

        if (ps.status == "Sedang Berlangsung") {
            builder.setPositiveButton("Tambah Waktu") { _, _ ->
                showTambahWaktuDialog(ps)
            }
            builder.setNegativeButton("Selesai") { _, _ ->
                lifecycleScope.launch {
                    ps.status = "Tersedia"
                    ps.durasiMenit = 0
                    ps.waktuMulai = 0
                    repository.update(ps)
                    Toast.makeText(
                        this@CekPSActivity,
                        "PS Bilik ${ps.bilik} selesai",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        } else {
            builder.setPositiveButton("Mulai Rental") { _, _ ->
                showTambahWaktuDialog(ps)
            }
            builder.setNegativeButton("Hapus Bilik") { _, _ ->
                showDeleteConfirmDialog(ps)
            }
        }

        builder.setNeutralButton("Tutup", null)
        builder.show()
    }

    private fun showTambahWaktuDialog(ps: PSData) {
        val input = EditText(this)
        input.hint = "Masukkan durasi (menit)"
        input.inputType = android.text.InputType.TYPE_CLASS_NUMBER

        val container = LinearLayout(this)
        container.setPadding(50, 20, 50, 20)
        container.addView(input)

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Tambah Waktu")
        builder.setView(container)

        builder.setPositiveButton("OK") { _, _ ->
            val durasi = input.text.toString().toIntOrNull()
            if (durasi != null && durasi > 0) {
                lifecycleScope.launch {
                    if (ps.status == "Tersedia") {
                        ps.status = "Sedang Berlangsung"
                        ps.waktuMulai = System.currentTimeMillis()
                        ps.durasiMenit = durasi
                    } else {
                        ps.durasiMenit += durasi
                    }
                    repository.update(ps)
                    Toast.makeText(
                        this@CekPSActivity,
                        "Waktu berhasil ditambahkan",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } else {
                Toast.makeText(
                    this,
                    "Durasi tidak valid",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        builder.setNegativeButton("Batal", null)
        builder.show()
    }

    private fun showDeleteConfirmDialog(ps: PSData) {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Hapus Bilik")
        builder.setMessage(
            "Apakah yakin ingin menghapus Bilik ${ps.bilik} (${ps.seriPS})?\n\n" +
                    "Data akan dihapus permanen."
        )

        builder.setPositiveButton("Hapus") { _, _ ->
            lifecycleScope.launch {
                repository.delete(ps)
                Toast.makeText(
                    this@CekPSActivity,
                    "Bilik ${ps.bilik} berhasil dihapus",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        builder.setNegativeButton("Batal", null)
        builder.show()
    }
}
