package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateConeBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateConeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateConeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateConeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cone Calculator"
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun setupCalculateButton() {
        binding.btnCalculate.setOnClickListener {
            calculateResults()
        }
    }

    private fun calculateResults() {
        val radiusInput = binding.etRadius.text.toString()
        val heightInput = binding.etHeight.text.toString()
        val slantHeightInput = binding.etSlantHeight.text.toString()

        if (radiusInput.isBlank() || heightInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val radius = radiusInput.toDouble()
            val height = heightInput.toDouble()
            val slantHeight = slantHeightInput.toDoubleOrNull() ?:
            Math.sqrt(radius * radius + height * height)

            val volume = CalculationUtils.calculateConeVolume(radius, height)
            val surfaceArea = CalculationUtils.calculateConeSurfaceArea(radius, slantHeight)

            displayResults(volume, surfaceArea)
        } catch (e: NumberFormatException) {
            // Error handling
        }
    }

    private fun displayResults(volume: Double, surfaceArea: Double) {
        binding.tvVolumeResult.text = getString(R.string.result_volume, CalculationUtils.formatResult(volume))
        binding.tvSurfaceAreaResult.text = getString(R.string.result_surface_area, CalculationUtils.formatResult(surfaceArea))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}