package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.widget.AppCompatButton
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.EquipmentModel


class EquipmentAdapter (
    val context: Context,
    private val todayList: List<EquipmentModel>,
) : RecyclerView.Adapter<EquipmentAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.equipment_list_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = todayList[position]

        holder.statusText.text = model.text
        holder.statusBtn.text = model.statusText
    }

    override fun getItemCount(): Int = todayList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val statusText: TextView = itemView.findViewById(R.id.statusText)
        val statusBtn: AppCompatButton = itemView.findViewById(R.id.statusBtn)
    }
}
