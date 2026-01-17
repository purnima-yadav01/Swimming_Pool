package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.OrderStatusModel
import com.swimming.pool.model.StatusState

class OrderStatusAdapter (
    private val context: Context,
    private val list: List<OrderStatusModel>
) : RecyclerView.Adapter<OrderStatusAdapter.StatusViewHolder>() {

    inner class StatusViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivStatus: View = itemView.findViewById(R.id.ivStatus)
        val viewLine: View = itemView.findViewById(R.id.viewLine)
        val tvTitle: TextView = itemView.findViewById(R.id.tvStatusTitle)
        val tvDate: TextView = itemView.findViewById(R.id.tvStatusDate)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StatusViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_status, parent, false)
        return StatusViewHolder(view)
    }

    override fun onBindViewHolder(holder: StatusViewHolder, position: Int) {

        val item = list[position]

        holder.tvTitle.text = item.title
        holder.tvDate.text = item.date

        when (item.state) {
            StatusState.COMPLETED -> {
                holder.ivStatus.setBackgroundResource(R.drawable.ic_status_completed)
                holder.viewLine.setBackgroundColor(
                    ContextCompat.getColor(context, R.color.green)
                )
            }

            StatusState.ACTIVE -> {
                holder.ivStatus.setBackgroundResource(R.drawable.ic_status_active)
                holder.viewLine.setBackgroundColor(
                    ContextCompat.getColor(context, R.color.outline_blue)
                )
            }

            StatusState.PENDING -> {
                holder.ivStatus.setBackgroundResource(R.drawable.ic_status_pending)
                holder.viewLine.setBackgroundColor(
                    ContextCompat.getColor(context, R.color.light_gray)
                )
            }
        }

        if (position == list.size - 1) {
            holder.viewLine.visibility = View.INVISIBLE
        } else {
            holder.viewLine.visibility = View.VISIBLE
        }
    }

    override fun getItemCount(): Int = list.size
}