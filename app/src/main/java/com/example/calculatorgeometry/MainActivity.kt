package com.example.calculatorgeometry

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.calculatorgeometry.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        binding.card2DShapes.setOnClickListener {
            val intent = Intent(this, Select2DShapeActivity::class.java)
            startActivity(intent)
        }

        binding.card3DShapes.setOnClickListener {
            val intent = Intent(this, Select3DShapeActivity::class.java)
            startActivity(intent)
        }
    }
}