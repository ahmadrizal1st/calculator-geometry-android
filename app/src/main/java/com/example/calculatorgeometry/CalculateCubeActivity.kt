package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateCubeBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateCubeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateCubeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateCubeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Cube Calculator"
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
        val sideInput = binding.etSide.text.toString()

        if (sideInput.isBlank()) {
            binding.etSide.error = "Please enter side length"
            return
        }

        try {
            val side = sideInput.toDouble()
            val volume = CalculationUtils.calculateCubeVolume(side)
            val surfaceArea = CalculationUtils.calculateCubeSurfaceArea(side)

            displayResults(volume, surfaceArea)
        } catch (e: NumberFormatException) {
            binding.etSide.error = "Please enter a valid number"
        }
    }

    private fun displayResults(volume: Double, surfaceArea: Double) {
        binding.tvVolumeResult.text = getString(R.string.result_volume, CalculationUtils.formatResult(volume))
        binding.tvSurfaceAreaResult.text = getString(R.string.result_surface_area, CalculationUtils.formatResult(surfaceArea))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}