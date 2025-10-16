package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateTriangularPyramidBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateTriangularPyramidActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateTriangularPyramidBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateTriangularPyramidBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Triangular Pyramid Calculator"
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
        val baseAreaInput = binding.etBaseArea.text.toString()
        val heightInput = binding.etHeight.text.toString()
        val perimeterInput = binding.etPerimeter.text.toString()
        val slantHeightInput = binding.etSlantHeight.text.toString()

        if (baseAreaInput.isBlank() || heightInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val baseArea = baseAreaInput.toDouble()
            val height = heightInput.toDouble()
            val perimeter = perimeterInput.toDoubleOrNull() ?: 0.0
            val slantHeight = slantHeightInput.toDoubleOrNull() ?: 0.0

            val volume = CalculationUtils.calculateTriangularPyramidVolume(baseArea, height)
            val surfaceArea = CalculationUtils.calculateTriangularPyramidSurfaceArea(baseArea, perimeter, slantHeight)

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