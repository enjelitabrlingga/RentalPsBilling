package com.example.rentalpsbilling

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnCekPS = findViewById<Button>(R.id.btnCekPS)
        val btnTambahPS = findViewById<Button>(R.id.btnTambahPS)
        val btnMaps = findViewById<Button>(R.id.btnMaps)

        btnCekPS.setOnClickListener {
            val intent = Intent(this, CekPSActivity::class.java)
            startActivity(intent)
        }

        btnTambahPS.setOnClickListener {
            val intent = Intent(this, TambahPSActivity::class.java)
            startActivity(intent)
        }

        btnMaps.setOnClickListener {
            val intent = Intent(this, MapsActivity::class.java)
            startActivity(intent)
        }
    }
}
