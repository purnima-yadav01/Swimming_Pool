package com.swimming.pool.customers.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.TestHistoryModel

class EstimateDeliveryAdapter (
    val context: Context,
    private val quickList: List<TestHistoryModel>,
) :
    RecyclerView.Adapter<EstimateDeliveryAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.estimate_deliver_address_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = quickList[position]

    }

    override fun getItemCount(): Int {
        return quickList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.productImg)
        val estimateTimeTv: TextView = itemView.findViewById(R.id.estimateTimeTv)
    }
}