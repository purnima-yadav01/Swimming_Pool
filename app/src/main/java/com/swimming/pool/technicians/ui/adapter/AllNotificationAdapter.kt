package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.swimming.pool.R
import com.swimming.pool.model.AllNotificationModel
import com.swimming.pool.technicians.ui.setting.AlertNotificationSettingsActivity
import com.swimming.pool.technicians.ui.setting.NotificationDetailsPageActivity

class AllNotificationAdapter (val context: Context, private var allNotificationList: List<AllNotificationModel>): RecyclerView.Adapter<AllNotificationAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ):ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.all_notification_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val model = allNotificationList[position]
        holder.titleTv.text = model.text
        Glide.with(holder.itemView.context)
            .load(model.image)
            .placeholder(R.drawable.notification)
            .error(R.drawable.notification)
            .into(holder.alertIcon)

        holder.itemView.setOnClickListener {
            val intent = Intent(context, NotificationDetailsPageActivity::class.java)
            context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
       return allNotificationList.size
    }

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        val alertIcon: ImageView = itemView.findViewById(R.id.alertIcon)
        val titleTv: TextView = itemView.findViewById(R.id.titleTv)
        val subTitleTv: TextView = itemView.findViewById(R.id.subTitleTv)

    }
}