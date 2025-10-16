package com.example.calculatorgeometry

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.calculatorgeometry.adapter.ShapeAdapter
import com.example.calculatorgeometry.databinding.ActivitySelect3dShapeBinding
import com.example.calculatorgeometry.model.ShapeData

class Select3DShapeActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySelect3dShapeBinding
    private lateinit var shapeAdapter: ShapeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelect3dShapeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupToolbar()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "3D Shapes"
        binding.toolbar.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    private fun setupRecyclerView() {
        shapeAdapter = ShapeAdapter(ShapeData.shapes3D) { shape ->
            navigateToCalculationActivity(shape.name)
        }

        binding.shapesRecyclerView.apply {
            layoutManager = GridLayoutManager(this@Select3DShapeActivity, 2)
            adapter = shapeAdapter
        }
    }

    private fun navigateToCalculationActivity(shapeName: String) {
        val intent = when (shapeName) {
            "cube" -> Intent(this, CalculateCubeActivity::class.java)
            "cuboid" -> Intent(this, CalculateCuboidActivity::class.java)
            "cylinder" -> Intent(this, CalculateCylinderActivity::class.java)
            "cone" -> Intent(this, CalculateConeActivity::class.java)
            "sphere" -> Intent(this, CalculateSphereActivity::class.java)
            "triangular_prism" -> Intent(this, CalculateTriangularPrismActivity::class.java)
            "square_pyramid" -> Intent(this, CalculateSquarePyramidActivity::class.java)
            "triangular_pyramid" -> Intent(this, CalculateTriangularPyramidActivity::class.java)
            else -> null
        }
        intent?.let { startActivity(it) }
    }
}