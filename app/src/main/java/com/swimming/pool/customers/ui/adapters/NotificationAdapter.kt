package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.viewmodel.NotificationResponse

class NotificationAdapter(
    private val onViewClick: (NotificationResponse.Datum) -> Unit,
    private val onDeleteClick: (NotificationResponse.Datum) -> Unit
) : RecyclerView.Adapter<NotificationAdapter.NotiViewHolder>() {

    private val notifications = mutableListOf<NotificationResponse.Datum>()

    fun submitList(list: List<NotificationResponse.Datum>) {
        notifications.clear()
        notifications.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotiViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return NotiViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotiViewHolder, position: Int) {
        val item = notifications[position]
        holder.bind(item)

        val isRead = item.isRead

        // 🟢 Set different background colors for read/unread
        if (isRead == 0) {
            // Unread notification
            holder.tvTitle.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.black))

        } else {
            holder.tvTitle.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.gray))
        }

        holder.itemView.setOnClickListener {
            onViewClick(item)
        }

        holder.ivDelete.setOnClickListener {
            onDeleteClick(item)
        }
    }

    override fun getItemCount(): Int = notifications.size

    class NotiViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvMessage: TextView = itemView.findViewById(R.id.tvMessage)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val ivDelete: ImageView = itemView.findViewById(R.id.ivDelete)

        fun bind(item: NotificationResponse.Datum) {
            tvTitle.text = item.heading ?: "No title"
            tvMessage.text = item.description ?: ""
            tvDate.text = item.createdAt ?: ""
        }
    }
}