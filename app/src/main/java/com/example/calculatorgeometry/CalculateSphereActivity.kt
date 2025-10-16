package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateSphereBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateSphereActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateSphereBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateSphereBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Sphere Calculator"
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

        if (radiusInput.isBlank()) {
            binding.etRadius.error = "Please enter radius"
            return
        }

        try {
            val radius = radiusInput.toDouble()
            val volume = CalculationUtils.calculateSphereVolume(radius)
            val surfaceArea = CalculationUtils.calculateSphereSurfaceArea(radius)

            displayResults(volume, surfaceArea)
        } catch (e: NumberFormatException) {
            binding.etRadius.error = "Please enter a valid number"
        }
    }

    private fun displayResults(volume: Double, surfaceArea: Double) {
        binding.tvVolumeResult.text = getString(R.string.result_volume, CalculationUtils.formatResult(volume))
        binding.tvSurfaceAreaResult.text = getString(R.string.result_surface_area, CalculationUtils.formatResult(surfaceArea))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}