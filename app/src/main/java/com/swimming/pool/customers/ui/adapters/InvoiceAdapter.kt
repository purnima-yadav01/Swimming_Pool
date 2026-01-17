package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.invoice.InvoiceDetailsActivity
import com.swimming.pool.data.InvoiceModel

class InvoiceAdapter(private val context: Context, private var invoiceList: List<InvoiceModel>):
    RecyclerView.Adapter<InvoiceAdapter.InvoiceViewHolder>() {
    inner class InvoiceViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvInvoiceNumber = view.findViewById<TextView>(R.id.tvInvoiceNumber)
        val tvDate = view.findViewById<TextView>(R.id.tvDate)
        val tvCustomerName = view.findViewById<TextView>(R.id.tvCustomerName)
        val tvPoolName = view.findViewById<TextView>(R.id.tvPoolName)
        val tvStatus = view.findViewById<TextView>(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): InvoiceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_invoice, parent, false)
        return InvoiceViewHolder(view)
    }

    override fun getItemCount(): Int = invoiceList.size

    override fun onBindViewHolder(holder: InvoiceViewHolder, position: Int) {
        val item = invoiceList[position]
        holder.tvInvoiceNumber.text = item.invoiceNumber
        holder.tvDate.text = item.date
        holder.tvCustomerName.text = item.customerName
        holder.tvPoolName.text = item.poolName
        holder.tvStatus.text = item.status

        holder.itemView.setOnClickListener {
            val intent = Intent(context, InvoiceDetailsActivity::class.java).apply {
                putExtra("invoiceNo", item.invoiceNumber)
                putExtra("date", item.date)
                putExtra("technician", item.customerName)
                putExtra("pool", item.poolName)
                putExtra("status", item.status)
            }
            context.startActivity(intent)
        }
    }

    fun filterList(filtered: List<InvoiceModel>) {
        invoiceList = filtered
        notifyDataSetChanged()
    }
}
