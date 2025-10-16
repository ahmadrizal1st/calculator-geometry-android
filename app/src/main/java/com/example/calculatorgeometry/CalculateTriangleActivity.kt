package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateTriangleBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateTriangleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateTriangleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateTriangleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Triangle Calculator"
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
        val sideAInput = binding.etSideA.text.toString()
        val sideBInput = binding.etSideB.text.toString()
        val sideCInput = binding.etSideC.text.toString()

        if (baseInput.isBlank() || heightInput.isBlank()) {
            binding.etBase.error = "Please enter base and height for area calculation"
            return
        }

        if (sideAInput.isBlank() || sideBInput.isBlank() || sideCInput.isBlank()) {
            binding.etSideA.error = "Please enter all three sides for perimeter calculation"
            return
        }

        try {
            val base = baseInput.toDouble()
            val height = heightInput.toDouble()
            val sideA = sideAInput.toDouble()
            val sideB = sideBInput.toDouble()
            val sideC = sideCInput.toDouble()

            val area = CalculationUtils.calculateTriangleArea(base, height)
            val perimeter = CalculationUtils.calculateTrianglePerimeter(sideA, sideB, sideC)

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