package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateParallelogramBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateParallelogramActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateParallelogramBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateParallelogramBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Parallelogram Calculator"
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

        if (baseInput.isBlank() || heightInput.isBlank()) {
            binding.etBase.error = "Please enter base and height"
            return
        }

        if (sideAInput.isBlank() || sideBInput.isBlank()) {
            binding.etSideA.error = "Please enter both sides"
            return
        }

        try {
            val base = baseInput.toDouble()
            val height = heightInput.toDouble()
            val sideA = sideAInput.toDouble()
            val sideB = sideBInput.toDouble()

            val area = CalculationUtils.calculateParallelogramArea(base, height)
            val perimeter = CalculationUtils.calculateParallelogramPerimeter(sideA, sideB)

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