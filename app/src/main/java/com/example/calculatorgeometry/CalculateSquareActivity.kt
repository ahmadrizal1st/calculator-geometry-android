package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateSquareBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateSquareActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateSquareBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateSquareBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Square Calculator"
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
            val area = CalculationUtils.calculateSquareArea(side)
            val perimeter = CalculationUtils.calculateSquarePerimeter(side)

            displayResults(area, perimeter)
        } catch (e: NumberFormatException) {
            binding.etSide.error = "Please enter a valid number"
        }
    }

    private fun displayResults(area: Double, perimeter: Double) {
        binding.tvAreaResult.text = getString(R.string.result_area, CalculationUtils.formatResult(area))
        binding.tvPerimeterResult.text = getString(R.string.result_perimeter, CalculationUtils.formatResult(perimeter))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}