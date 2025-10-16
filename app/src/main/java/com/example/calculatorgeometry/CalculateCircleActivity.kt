package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateCircleBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateCircleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateCircleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateCircleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Circle Calculator"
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
            val area = CalculationUtils.calculateCircleArea(radius)
            val perimeter = CalculationUtils.calculateCirclePerimeter(radius)

            displayResults(area, perimeter)
        } catch (e: NumberFormatException) {
            binding.etRadius.error = "Please enter a valid number"
        }
    }

    private fun displayResults(area: Double, perimeter: Double) {
        binding.tvAreaResult.text = getString(R.string.result_area, CalculationUtils.formatResult(area))
        binding.tvPerimeterResult.text = getString(R.string.result_perimeter, CalculationUtils.formatResult(perimeter))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}