package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.VisitModel
import com.swimming.pool.technicians.ui.record.RecordDetailsActivity

class RecordsAdapter(private val context: Context, private val visitList: List<VisitModel>
) : RecyclerView.Adapter<RecordsAdapter.VisitViewHolder>() {

    inner class VisitViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTaskName: TextView = view.findViewById(R.id.tvTaskName)
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VisitViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.record_tasks, parent, false)
        return VisitViewHolder(view)
    }

    override fun onBindViewHolder(holder: VisitViewHolder, position: Int) {

        val visit = visitList[position]
        holder.tvTaskName.text = visit.taskName
        holder.tvDate.text = visit.date
        holder.tvStatus.text = visit.status

        // Badge color logic
        when (visit.status.lowercase()) {
            "completed" -> holder.tvStatus.setBackgroundResource(R.drawable.bg_status_completed)
            "pending" -> holder.tvStatus.setBackgroundResource(R.drawable.bg_status_pending)
            "alert" -> holder.tvStatus.setBackgroundResource(R.drawable.bg_status_alert)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(context, RecordDetailsActivity::class.java)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = visitList.size
}
