package com.david.torok.finalprojectapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView

    private lateinit var editText1: EditText
    private lateinit var editText2: EditText

    private lateinit var button1instance: Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textView = findViewById<TextView>(R.id.textView1)

        editText1 = findViewById<EditText>(R.id.editText1)
        editText2 = findViewById<EditText>(R.id.editText2)

        val button1instance = findViewById<Button>(R.id.button1)
        button1instance.setOnClickListener(View.OnClickListener {
            textView.text = editText1.text
        })

        val button1instance2 = findViewById<Button>(R.id.button2)
        button1instance2.setOnClickListener(View.OnClickListener {
            textView.text = editText2.text
        })
    }
}