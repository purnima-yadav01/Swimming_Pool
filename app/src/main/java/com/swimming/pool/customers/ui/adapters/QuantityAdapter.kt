package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.QuantityModel

class QuantityAdapter(
    val context: Context, private val quantityList: List<QuantityModel>,
    private val onClick: (QuantityModel) -> Unit
) : RecyclerView.Adapter<QuantityAdapter.ViewHolder>() {


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.quantity_layout, parent, false)
        return ViewHolder(view)

    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = quantityList[position]
        holder.quantityTv.text = model.quantityText.toString()

        if (model.isSelected) {
            holder.quantityTv.setBackgroundResource(R.drawable.outline_button)
        } else {
            holder.quantityTv.setBackgroundResource(R.drawable.black_bg_border)
        }

        holder.itemView.setOnClickListener {
            quantityList.forEach { it.isSelected = false }
            model.isSelected = true
            notifyDataSetChanged()
            onClick(model)
        }
    }

    override fun getItemCount(): Int {
        return quantityList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val quantityTv: TextView = itemView.findViewById(R.id.quantityTv)
    }
}