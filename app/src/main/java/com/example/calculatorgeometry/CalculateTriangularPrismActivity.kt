package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateTriangularPrismBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateTriangularPrismActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateTriangularPrismBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateTriangularPrismBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Triangular Prism Calculator"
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
        val baseInput = binding.etBase.text.toString()
        val heightInput = binding.etHeight.text.toString()
        val lengthInput = binding.etLength.text.toString()
        val sideAInput = binding.etSideA.text.toString()
        val sideBInput = binding.etSideB.text.toString()
        val sideCInput = binding.etSideC.text.toString()

        if (baseInput.isBlank() || heightInput.isBlank() || lengthInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val base = baseInput.toDouble()
            val height = heightInput.toDouble()
            val length = lengthInput.toDouble()
            val sideA = sideAInput.toDoubleOrNull() ?: 0.0
            val sideB = sideBInput.toDoubleOrNull() ?: 0.0
            val sideC = sideCInput.toDoubleOrNull() ?: 0.0

            val volume = CalculationUtils.calculateTriangularPrismVolume(base, height, length)
            val surfaceArea = CalculationUtils.calculateTriangularPrismSurfaceArea(base, height, length, sideA, sideB, sideC)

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