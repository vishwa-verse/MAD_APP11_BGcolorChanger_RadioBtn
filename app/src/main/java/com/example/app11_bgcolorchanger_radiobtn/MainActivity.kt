package com.example.app11_bgcolorchanger_radiobtn

import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val colorRG : RadioGroup = findViewById(R.id.colorRG)
        val tv : TextView = findViewById(R.id.titleTV)
        val mainLayout : LinearLayout = findViewById(R.id.main)

        colorRG.setOnCheckedChangeListener { _ , isChecked ->
            when(isChecked){
                R.id.rbRed -> {
                    mainLayout.setBackgroundColor(Color.RED)
                    tv.text = "Background Color : RED"
                }
                R.id.rbGreen -> {
                    mainLayout.setBackgroundColor(Color.GREEN)
                    tv.text = "Background Color : GREEN"
                }
                R.id.rbBlue -> {
                    mainLayout.setBackgroundColor(Color.BLUE)
                    tv.text = "Background Color : BLUE"
                }

            }
        }


    }
}