package com.example.projeto1

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat

    class MainActivity : AppCompatActivity(), SensorEventListener, LocationListener {

        var mSensorManager: SensorManager? = null
        var mLocationManager: LocationManager? = null

        var txtLatitude: TextView? = null
        var txtLongitude: TextView? = null

        companion object {
            private const val PERMISSION_REQUEST_LOCATION =
                1001 // Escolha qualquer valor inteiro que você deseja
        }

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_main)

            txtLongitude = findViewById(R.id.txtLongitude)
            txtLatitude = findViewById(R.id.txtLatitude)

            val btn1 = findViewById<Button>(R.id.btnInicio)
            val btn2 = findViewById<Button>(R.id.btnFinalizar)

            mLocationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager


            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ),
                    PERMISSION_REQUEST_LOCATION
                )
            } else {
                // As permissões já foram concedidas, inicie o monitoramento da localização
                startLocationUpdates()
            }

            btn1.setOnClickListener {
                startLocationUpdates()


                    mLocationManager!!.requestLocationUpdates(
                        LocationManager.GPS_PROVIDER,
                        1000,
                        0f,
                        this
                    )


            }

            btn2.setOnClickListener {
                stopLocationUpdates()
            }
        }

        private fun startLocationUpdates() {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                try {
                    mLocationManager!!.requestLocationUpdates(
                        LocationManager.GPS_PROVIDER,
                        1000,
                        0f,
                        this
                    )
                } catch (ex: SecurityException) {
                    ex.printStackTrace()
                    Toast.makeText(this, "Permissão de localização negada", Toast.LENGTH_LONG).show()
                }
            } else {
                // Se as permissões não foram concedidas, solicite-as
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION
                    ),
                    PERMISSION_REQUEST_LOCATION
                )
            }

        }



        private fun stopLocationUpdates() {
            mLocationManager!!.removeUpdates(this)
        }



        override fun onSensorChanged(p0: SensorEvent) {
            }

            override fun onAccuracyChanged(p0: Sensor?, p1: Int) {

            }

            override fun onLocationChanged(p0: Location) {
                txtLatitude!!.text = p0.latitude.toString()
                txtLongitude!!.text = p0.longitude.toString()
            }

        }
