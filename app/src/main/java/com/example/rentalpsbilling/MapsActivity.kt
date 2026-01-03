package com.example.rentalpsbilling

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import kotlinx.coroutines.launch

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap
    private lateinit var fusedLocationClient: FusedLocationProviderClient


    private val rentalJogja = LatLng(-7.7956, 110.3695)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maps)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        val mapFragment =
            supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap


        mMap.addMarker(
            MarkerOptions()
                .position(rentalJogja)
                .title("Rental PS Jogja")
        )

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(rentalJogja, 14f))

        ambilLokasiUser()
    }

    private fun ambilLokasiUser() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
            return
        }

        mMap.isMyLocationEnabled = true

        fusedLocationClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                val userLatLng = LatLng(location.latitude, location.longitude)

                mMap.addMarker(
                    MarkerOptions()
                        .position(userLatLng)
                        .title("Lokasi Kamu")
                )

                val jarakMeter = hitungJarak(userLatLng, rentalJogja)
                val jarakKm = jarakMeter / 1000

                Toast.makeText(
                    this,
                    "Jarak ke Rental: %.2f km".format(jarakKm),
                    Toast.LENGTH_LONG
                ).show()

                simpanLokasi(userLatLng)
            }
        }
    }

    private fun hitungJarak(user: LatLng, rental: LatLng): Float {
        val result = FloatArray(1)
        android.location.Location.distanceBetween(
            user.latitude, user.longitude,
            rental.latitude, rental.longitude,
            result
        )
        return result[0]
    }

    private fun simpanLokasi(latLng: LatLng) {
        val db = LokasiDatabase.getDatabase(this)

        lifecycleScope.launch {
            db.lokasiDao().insert(
                LokasiEntity(
                    latitude = latLng.latitude,
                    longitude = latLng.longitude,
                    waktu = System.currentTimeMillis()
                )
            )
        }
    }
}
