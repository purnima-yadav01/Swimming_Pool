package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.home.PoolStatusListResponse

class PoolHistoryAdapter : RecyclerView.Adapter<PoolHistoryAdapter.PoolHistoryViewHolder>() {
    private val items = mutableListOf<PoolStatusListResponse.Datum>()

    inner class PoolHistoryViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvChlorine: TextView = view.findViewById(R.id.tvChlorine)
        val tvPH: TextView = view.findViewById(R.id.tvPH)
        val tvAlkalinity: TextView = view.findViewById(R.id.tvAlkalinity)
        val tvTmepreture: TextView = view.findViewById(R.id.tvTemperature)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PoolHistoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pool_history, parent, false)
        return PoolHistoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: PoolHistoryViewHolder, position: Int) {
        val item = items[position]

        // safe null-handling
        val date = item.date ?: ""
        val chlorine = item.chlorine ?: ""
        val ph = item.ph ?: ""
        val alkalinity = item.alkalinity ?: ""
        val temperature = item.temperature ?: ""

        holder.tvDate.text = date
        holder.tvChlorine.text = "Chlorine: $chlorine ppm"
        holder.tvPH.text = "pH: $ph"
        holder.tvAlkalinity.text = "Alkalinity: $alkalinity ppm"
        holder.tvTmepreture.text = "Temperature: $temperature°C"


    }

    override fun getItemCount(): Int = items.size

    fun updateList(newList: List<PoolStatusListResponse.Datum?>) {
        items.clear()
        newList.filterNotNull().also { items.addAll(it) }
        notifyDataSetChanged()
    }
}

