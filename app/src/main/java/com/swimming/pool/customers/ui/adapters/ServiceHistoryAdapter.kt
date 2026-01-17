package com.swimming.pool.customers.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.data.ServiceHistoryModel

class ServiceHistoryAdapter(private var serviceList: List<ServiceHistoryModel>
) : RecyclerView.Adapter<ServiceHistoryAdapter.ServiceViewHolder>() {
    inner class ServiceViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvDate: TextView = view.findViewById(R.id.tvDate)
        val tvTechnician: TextView = view.findViewById(R.id.tvTechnician)
        val tvChemicals: TextView = view.findViewById(R.id.tvChemicals)
        val tvPool: TextView = view.findViewById(R.id.tvPool)
        val tvStatus: TextView = view.findViewById(R.id.tvStatus)
        val tvInvoiceNo: TextView = view.findViewById(R.id.tvInvoiceNo)
        val tvFilter: TextView = view.findViewById(R.id.tvFilter)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_service_history, parent, false)
        return ServiceViewHolder(view)
    }

    override fun getItemCount(): Int = serviceList.size

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val item = serviceList[position]
        holder.tvDate.text = item.date
        holder.tvTechnician.text = item.technician
        holder.tvChemicals.text = item.chemicals
        holder.tvPool.text = item.poolName
        holder.tvStatus.text = item.status
        holder.tvInvoiceNo.text = item.invoiceNo
    }

    fun filterList(filtered: List<ServiceHistoryModel>) {
        serviceList = filtered
        notifyDataSetChanged()
    }
}
