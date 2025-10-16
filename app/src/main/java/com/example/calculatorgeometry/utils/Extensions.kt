package com.example.calculatorgeometry.utils

import android.widget.EditText

fun EditText.getDoubleValue(): Double? {
    return try {
        this.text.toString().toDouble()
    } catch (e: NumberFormatException) {
        null
    }
}

fun EditText.getDoubleValueOrDefault(default: Double = 0.0): Double {
    return try {
        this.text.toString().toDouble()
    } catch (e: NumberFormatException) {
        default
    }
}

fun EditText.setError(message: String) {
    this.error = message
    this.requestFocus()
}