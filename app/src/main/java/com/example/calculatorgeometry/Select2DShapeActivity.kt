package com.example.calculatorgeometry

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.calculatorgeometry.adapter.ShapeAdapter
import com.example.calculatorgeometry.databinding.ActivitySelect2dShapeBinding
import com.example.calculatorgeometry.model.ShapeData

class Select2DShapeActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySelect2dShapeBinding
    private lateinit var shapeAdapter: ShapeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelect2dShapeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupToolbar()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "2D Shapes"
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        shapeAdapter = ShapeAdapter(ShapeData.shapes2D) { shape ->
            navigateToCalculationActivity(shape.name)
        }

        binding.shapesRecyclerView.apply {
            layoutManager = GridLayoutManager(this@Select2DShapeActivity, 2)
            adapter = shapeAdapter
        }
    }

    private fun navigateToCalculationActivity(shapeName: String) {
        val intent = when (shapeName) {
            "square" -> Intent(this, CalculateSquareActivity::class.java)
            "rectangle" -> Intent(this, CalculateRectangleActivity::class.java)
            "triangle" -> Intent(this, CalculateTriangleActivity::class.java)
            "circle" -> Intent(this, CalculateCircleActivity::class.java)
            "parallelogram" -> Intent(this, CalculateParallelogramActivity::class.java)
            "trapezoid" -> Intent(this, CalculateTrapezoidActivity::class.java)
            "rhombus" -> Intent(this, CalculateRhombusActivity::class.java)
            "kite" -> Intent(this, CalculateKiteActivity::class.java)
            else -> null
        }
        intent?.let { startActivity(it) }
    }
}