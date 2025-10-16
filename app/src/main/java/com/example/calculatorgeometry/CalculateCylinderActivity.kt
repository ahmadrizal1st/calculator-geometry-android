package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateCylinderBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateCylinderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateCylinderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateCylinderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cylinder Calculator"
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

        if (radiusInput.isBlank() || heightInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val radius = radiusInput.toDouble()
            val height = heightInput.toDouble()
            val volume = CalculationUtils.calculateCylinderVolume(radius, height)
            val surfaceArea = CalculationUtils.calculateCylinderSurfaceArea(radius, height)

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