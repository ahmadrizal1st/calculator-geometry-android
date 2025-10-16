package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateCuboidBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateCuboidActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateCuboidBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateCuboidBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cuboid Calculator"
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
        val lengthInput = binding.etLength.text.toString()
        val widthInput = binding.etWidth.text.toString()
        val heightInput = binding.etHeight.text.toString()

        if (lengthInput.isBlank() || widthInput.isBlank() || heightInput.isBlank()) {
            // Error handling
            return
        }

        try {
            val length = lengthInput.toDouble()
            val width = widthInput.toDouble()
            val height = heightInput.toDouble()

            val volume = CalculationUtils.calculateCuboidVolume(length, width, height)
            val surfaceArea = CalculationUtils.calculateCuboidSurfaceArea(length, width, height)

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