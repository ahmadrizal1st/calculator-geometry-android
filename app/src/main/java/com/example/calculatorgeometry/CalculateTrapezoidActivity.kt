package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateTrapezoidBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateTrapezoidActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateTrapezoidBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateTrapezoidBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Trapezoid Calculator"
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
        val base1Input = binding.etBase1.text.toString()
        val base2Input = binding.etBase2.text.toString()
        val heightInput = binding.etHeight.text.toString()
        val sideAInput = binding.etSideA.text.toString()
        val sideBInput = binding.etSideB.text.toString()
        val sideCInput = binding.etSideC.text.toString()
        val sideDInput = binding.etSideD.text.toString()

        if (base1Input.isBlank() || base2Input.isBlank() || heightInput.isBlank()) {
            binding.etBase1.error = "Please enter both bases and height"
            return
        }

        try {
            val base1 = base1Input.toDouble()
            val base2 = base2Input.toDouble()
            val height = heightInput.toDouble()
            val sideA = sideAInput.toDoubleOrNull() ?: 0.0
            val sideB = sideBInput.toDoubleOrNull() ?: 0.0
            val sideC = sideCInput.toDoubleOrNull() ?: 0.0
            val sideD = sideDInput.toDoubleOrNull() ?: 0.0

            val area = CalculationUtils.calculateTrapezoidArea(base1, base2, height)
            val perimeter = CalculationUtils.calculateTrapezoidPerimeter(sideA, sideB, sideC, sideD)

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