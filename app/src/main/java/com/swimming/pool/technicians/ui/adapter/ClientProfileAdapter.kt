package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.TestHistoryModel
import com.swimming.pool.technicians.ui.clients.ClientProfileDetailsActivity

class ClientProfileAdapter(
    val context: Context,
    private val todayList: List<TestHistoryModel>,
) : RecyclerView.Adapter<ClientProfileAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.clients_profiles_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = todayList[position]

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ClientProfileDetailsActivity::class.java)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = todayList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    }
}