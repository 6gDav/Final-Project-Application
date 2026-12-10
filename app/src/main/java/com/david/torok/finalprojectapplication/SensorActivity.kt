package com.david.torok.finalprojectapplication

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SensorActivity : AppCompatActivity(), SensorEventListener {
    private lateinit var sensorManagger: SensorManager
    private var gravitySensor: Sensor? = null


    private lateinit var textx: TextView
    private lateinit var texty: TextView
    private lateinit var textz: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sensor)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        sensorManagger = getSystemService(SENSOR_SERVICE) as SensorManager
        val sensor: List<Sensor> = sensorManagger.getSensorList(Sensor.TYPE_GRAVITY)
        for (s: Sensor in sensor) {
            Log.d("Gravity", s.name)
        }

        gravitySensor = sensorManagger.getDefaultSensor(Sensor.TYPE_GRAVITY)

        textx = findViewById<TextView>(R.id.textViewX)
        texty = findViewById<TextView>(R.id.textViewY)
        textz = findViewById<TextView>(R.id.textViewZ)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }

    override fun onSensorChanged(event: SensorEvent?) {
        val x = event?.values?.get(0)
        val y = event?.values?.get(1)
        val z = event?.values?.get(2)

        textx.text = x.toString()
        texty.text = y.toString()
        textz.text = z.toString()
    }

    override fun onResume() {
        super.onResume()

        gravitySensor?.also {
            sensorManagger.registerListener(this, gravitySensor, SensorManager.SENSOR_DELAY_NORMAL)
        }
    }

    override fun onPause() {
        super.onPause()

        gravitySensor?.also {
            sensorManagger.unregisterListener(this)
        }
    }
}