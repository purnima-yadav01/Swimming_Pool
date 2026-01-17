package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.PoolTypeModel

class PoolLocalClimateAdapter  (
    private val list: List<PoolTypeModel>,
    private val onItemClick: (PoolTypeModel) -> Unit
) : RecyclerView.Adapter<PoolLocalClimateAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvPoolTypeName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.pool_type_list_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.tvName.text = item.name

        holder.itemView.setOnClickListener {

            list.forEach { it.isSelected = false }
            item.isSelected = true
            notifyDataSetChanged()
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = list.size
}
