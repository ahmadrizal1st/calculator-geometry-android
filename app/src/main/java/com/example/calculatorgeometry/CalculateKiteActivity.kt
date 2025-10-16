package com.example.calculatorgeometry

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculatorgeometry.databinding.ActivityCalculateKiteBinding
import com.example.calculatorgeometry.utils.CalculationUtils

class CalculateKiteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculateKiteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCalculateKiteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbar()
        setupCalculateButton()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Kite Calculator"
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
        val sideAInput = binding.etSideA.text.toString()
        val sideBInput = binding.etSideB.text.toString()

        if (diagonal1Input.isBlank() || diagonal2Input.isBlank()) {
            binding.etDiagonal1.error = "Please enter both diagonals"
            return
        }

        if (sideAInput.isBlank() || sideBInput.isBlank()) {
            binding.etSideA.error = "Please enter both sides"
            return
        }

        try {
            val diagonal1 = diagonal1Input.toDouble()
            val diagonal2 = diagonal2Input.toDouble()
            val sideA = sideAInput.toDouble()
            val sideB = sideBInput.toDouble()

            val area = CalculationUtils.calculateKiteArea(diagonal1, diagonal2)
            val perimeter = CalculationUtils.calculateKitePerimeter(sideA, sideB)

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