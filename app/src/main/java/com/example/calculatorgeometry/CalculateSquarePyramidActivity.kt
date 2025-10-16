package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateSquarePyramidBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateSquarePyramidActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateSquarePyramidBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateSquarePyramidBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Square Pyramid Calculator"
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
        val baseSideInput = binding.etBaseSide.text.toString()
        val heightInput = binding.etHeight.text.toString()
        val slantHeightInput = binding.etSlantHeight.text.toString()

        if (baseSideInput.isBlank() || heightInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val baseSide = baseSideInput.toDouble()
            val height = heightInput.toDouble()
            val slantHeight = slantHeightInput.toDoubleOrNull() ?:
            Math.sqrt((baseSide/2) * (baseSide/2) + height * height)

            val volume = CalculationUtils.calculateSquarePyramidVolume(baseSide, height)
            val surfaceArea = CalculationUtils.calculateSquarePyramidSurfaceArea(baseSide, slantHeight)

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