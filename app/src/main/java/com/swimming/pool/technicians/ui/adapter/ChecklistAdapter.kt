package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.ChecklistServiceModel

class ChecklistAdapter(
    val context: Context,
    private val todayList: List<ChecklistServiceModel>,
) : RecyclerView.Adapter<ChecklistAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.checklist_service_list_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = todayList[position]
        holder.serviceTv.text = model.text

        holder.checkIcon.visibility = if (model.isChecked) View.VISIBLE else View.GONE

        holder.itemView.setOnClickListener {

            model.isChecked = !model.isChecked
            notifyItemChanged(position)

        }

    }

    override fun getItemCount(): Int = todayList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val serviceTv: TextView = itemView.findViewById(R.id.serviceTv)
        val checkIcon: ImageView = itemView.findViewById(R.id.checkIcon)

    }
}
