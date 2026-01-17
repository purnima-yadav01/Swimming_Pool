package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.Equipment

class EquipmentAdapter(private var items: List<Equipment>): RecyclerView.Adapter<EquipmentAdapter.EquipmentViewHolder>() {

    inner class EquipmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvTitle)
        val tvInstall: TextView = itemView.findViewById(R.id.tvInstalledDate)
        val tvMaintenance: TextView = itemView.findViewById(R.id.tvMaintenanceDate)
        val tvWarranty: TextView = itemView.findViewById(R.id.tvWarrantyDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EquipmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipment, parent, false)
        return EquipmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: EquipmentViewHolder, position: Int) {
        val equipment = items[position]
        holder.tvName.text = equipment.name
        holder.tvInstall.text = "Installed: ${equipment.installDate}"
        holder.tvMaintenance.text = "Last Maintenance: ${equipment.lastMaintenance}"
        holder.tvWarranty.text = "Warranty till: ${equipment.warrantyDate}"
    }

    override fun getItemCount(): Int = items.size

    fun submitList(newList: List<Equipment>) {
        items = newList
        notifyDataSetChanged()
    }
}
