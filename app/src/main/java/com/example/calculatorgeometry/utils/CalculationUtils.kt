package com.example.calculatorgeometry.utils

import android.annotation.SuppressLint
import kotlin.math.PI

object CalculationUtils {

    // 2D Shape Calculations
    fun calculateSquareArea(side: Double): Double = side * side
    fun calculateSquarePerimeter(side: Double): Double = 4 * side

    fun calculateRectangleArea(length: Double, width: Double): Double = length * width
    fun calculateRectanglePerimeter(length: Double, width: Double): Double = 2 * (length + width)

    fun calculateTriangleArea(base: Double, height: Double): Double = 0.5 * base * height
    fun calculateTrianglePerimeter(sideA: Double, sideB: Double, sideC: Double): Double = sideA + sideB + sideC

    fun calculateCircleArea(radius: Double): Double = PI * radius * radius
    fun calculateCirclePerimeter(radius: Double): Double = 2 * PI * radius

    fun calculateParallelogramArea(base: Double, height: Double): Double = base * height
    fun calculateParallelogramPerimeter(sideA: Double, sideB: Double): Double = 2 * (sideA + sideB)

    fun calculateTrapezoidArea(base1: Double, base2: Double, height: Double): Double = 0.5 * (base1 + base2) * height
    fun calculateTrapezoidPerimeter(sideA: Double, sideB: Double, sideC: Double, sideD: Double): Double = sideA + sideB + sideC + sideD

    fun calculateRhombusArea(diagonal1: Double, diagonal2: Double): Double = 0.5 * diagonal1 * diagonal2
    fun calculateRhombusPerimeter(side: Double): Double = 4 * side

    fun calculateKiteArea(diagonal1: Double, diagonal2: Double): Double = 0.5 * diagonal1 * diagonal2
    fun calculateKitePerimeter(sideA: Double, sideB: Double): Double = 2 * (sideA + sideB)

    // 3D Shape Calculations
    fun calculateCubeVolume(side: Double): Double = side * side * side
    fun calculateCubeSurfaceArea(side: Double): Double = 6 * side * side

    fun calculateCuboidVolume(length: Double, width: Double, height: Double): Double = length * width * height
    fun calculateCuboidSurfaceArea(length: Double, width: Double, height: Double): Double = 2 * (length * width + length * height + width * height)

    fun calculateCylinderVolume(radius: Double, height: Double): Double = PI * radius * radius * height
    fun calculateCylinderSurfaceArea(radius: Double, height: Double): Double = 2 * PI * radius * (radius + height)

    fun calculateConeVolume(radius: Double, height: Double): Double = (1.0 / 3.0) * PI * radius * radius * height
    fun calculateConeSurfaceArea(radius: Double, slantHeight: Double): Double = PI * radius * (radius + slantHeight)

    fun calculateSphereVolume(radius: Double): Double = (4.0 / 3.0) * PI * radius * radius * radius
    fun calculateSphereSurfaceArea(radius: Double): Double = 4 * PI * radius * radius

    fun calculateTriangularPrismVolume(base: Double, height: Double, length: Double): Double = 0.5 * base * height * length
    fun calculateTriangularPrismSurfaceArea(base: Double, height: Double, length: Double, sideA: Double, sideB: Double, sideC: Double): Double {
        val baseArea = 0.5 * base * height
        return 2 * baseArea + length * (sideA + sideB + sideC)
    }

    fun calculateSquarePyramidVolume(baseSide: Double, height: Double): Double = (1.0 / 3.0) * baseSide * baseSide * height
    fun calculateSquarePyramidSurfaceArea(baseSide: Double, slantHeight: Double): Double = baseSide * baseSide + 2 * baseSide * slantHeight

    fun calculateTriangularPyramidVolume(baseArea: Double, height: Double): Double = (1.0 / 3.0) * baseArea * height
    fun calculateTriangularPyramidSurfaceArea(baseArea: Double, perimeter: Double, slantHeight: Double): Double = baseArea + 0.5 * perimeter * slantHeight

    // Format result to 2 decimal places
    @SuppressLint("DefaultLocale")
    fun formatResult(value: Double): String = String.format("%.2f", value)
}