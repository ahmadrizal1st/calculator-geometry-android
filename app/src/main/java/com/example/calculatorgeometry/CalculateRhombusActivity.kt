package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateRhombusBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateRhombusActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateRhombusBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateRhombusBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Rhombus Calculator"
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
        val diagonal1Input = binding.etDiagonal1.text.toString()
        val diagonal2Input = binding.etDiagonal2.text.toString()
        val sideInput = binding.etSide.text.toString()

        if (diagonal1Input.isBlank() || diagonal2Input.isBlank()) {
            binding.etDiagonal1.error = "Please enter both diagonals"
            return
        }

        if (sideInput.isBlank()) {
            binding.etSide.error = "Please enter side length"
            return
        }

        try {
            val diagonal1 = diagonal1Input.toDouble()
            val diagonal2 = diagonal2Input.toDouble()
            val side = sideInput.toDouble()

            val area = CalculationUtils.calculateRhombusArea(diagonal1, diagonal2)
            val perimeter = CalculationUtils.calculateRhombusPerimeter(side)

            displayResults(area, perimeter)
        } catch (e: NumberFormatException) {
            // Error handling
        }
    }

    private fun displayResults(area: Double, perimeter: Double) {
        binding.tvAreaResult.text = getString(R.string.result_area, CalculationUtils.formatResult(area))
        binding.tvPerimeterResult.text = getString(R.string.result_perimeter, CalculationUtils.formatResult(perimeter))
        binding.layoutResults.visibility = android.view.View.VISIBLE
    }
}