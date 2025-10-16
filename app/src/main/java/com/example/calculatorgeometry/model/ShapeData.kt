package com.example.calculatorgeometry.model
import com.example.calculatorgeometry.R

data class Shape(
    val name: String,
    val displayName: String,
    val iconResId: Int,
    val type: String // "2D" or "3D"
)

object ShapeData {
    val shapes2D = listOf(
        Shape("square", "Square", R.drawable.ic_square, "2D"),
        Shape("rectangle", "Rectangle", R.drawable.ic_rectangle, "2D"),
        Shape("triangle", "Triangle", R.drawable.ic_triangle, "2D"),
        Shape("circle", "Circle", R.drawable.ic_circle, "2D"),
        Shape("parallelogram", "Parallelogram", R.drawable.ic_parallelogram, "2D"),
        Shape("trapezoid", "Trapezoid", R.drawable.ic_trapezoid, "2D"),
        Shape("rhombus", "Rhombus", R.drawable.ic_rhombus, "2D"),
        Shape("kite", "Kite", R.drawable.ic_kite, "2D")
    )

    val shapes3D = listOf(
        Shape("cube", "Cube", R.drawable.ic_cube, "3D"),
        Shape("cuboid", "Cuboid", R.drawable.ic_cuboid, "3D"),
        Shape("cylinder", "Cylinder", R.drawable.ic_cylinder, "3D"),
        Shape("cone", "Cone", R.drawable.ic_cone, "3D"),
        Shape("sphere", "Sphere", R.drawable.ic_sphere, "3D"),
        Shape("triangular_prism", "Triangular Prism", R.drawable.ic_triangular_prism, "3D"),
        Shape("square_pyramid", "Square Pyramid", R.drawable.ic_square_pyramid, "3D"),
        Shape("triangular_pyramid", "Triangular Pyramid", R.drawable.ic_triangular_pyramid, "3D")
    )
}