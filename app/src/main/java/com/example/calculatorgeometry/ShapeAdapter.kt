package com.example.calculatorgeometry.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.calculatorgeometry.R
import com.example.calculatorgeometry.model.Shape

class ShapeAdapter(
    private val shapes: List<Shape>,
    private val onItemClick: (Shape) -> Unit
) : RecyclerView.Adapter<ShapeAdapter.ShapeViewHolder>() {

    inner class ShapeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val shapeIcon: ImageView = itemView.findViewById(R.id.shapeIcon)
        private val shapeName: TextView = itemView.findViewById(R.id.shapeName)

        fun bind(shape: Shape) {
            shapeIcon.setImageResource(shape.iconResId)
            shapeName.text = shape.displayName

            itemView.setOnClickListener {
                onItemClick(shape)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShapeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_shape, parent, false)
        return ShapeViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShapeViewHolder, position: Int) {
        holder.bind(shapes[position])
    }

    override fun getItemCount(): Int = shapes.size
}