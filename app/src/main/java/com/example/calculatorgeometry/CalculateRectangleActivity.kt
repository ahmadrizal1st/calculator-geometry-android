package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateRectangleBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateRectangleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateRectangleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateRectangleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Rectangle Calculator"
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

        if (lengthInput.isBlank()) {
            binding.etLength.error = "Please enter length"
            return
        }

        if (widthInput.isBlank()) {
            binding.etWidth.error = "Please enter width"
            return
        }

        try {
            val length = lengthInput.toDouble()
            val width = widthInput.toDouble()
            val area = CalculationUtils.calculateRectangleArea(length, width)
            val perimeter = CalculationUtils.calculateRectanglePerimeter(length, width)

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