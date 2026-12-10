package com.david.torok.finalprojectapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class SecondActivity : AppCompatActivity() {
    private lateinit var viewText2: TextView
    private lateinit var editText4: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewText2 = findViewById<TextView>(R.id.textView2)
        editText4 = findViewById<EditText>(R.id.editText4)

        viewText2.text = TextViewSzoveg.textEdigSzovege
        editText4.text = TextViewSzoveg.textEdigSzovege2

        val recycleViewEl: RecyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val button3El: Button = findViewById<Button>(R.id.button3)

        button3El.setOnClickListener(View.OnClickListener {
            val sensorActivity = Intent(this, SensorActivity::class.java)
            startActivity(sensorActivity)
        })

    }
}