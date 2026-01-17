package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.CancelReasonModel

class AlertSettingsAdapter(val context: Context, private val alertList: List<CancelReasonModel>) :
    RecyclerView.Adapter<AlertSettingsAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.alert_settings_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = alertList[position]
        holder.alertText.text = model.text

    }

    override fun getItemCount(): Int {
        return alertList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val alertText: TextView = itemView.findViewById(R.id.alertNameTv)
    }
}