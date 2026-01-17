package com.swimming.pool.customers.ui.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.swimming.pool.R
import com.swimming.pool.customers.ui.myorders.OrderDetailsActivity
import com.swimming.pool.data.Order
import com.swimming.pool.model.CancelReasonModel

class OrdersAdapter(
    private val context: Context,
    private val orders: List<Order>
) : RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    inner class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvOrderId: TextView = itemView.findViewById(R.id.tvOrderId)
        val tvOrderDate: TextView = itemView.findViewById(R.id.tvOrderDate)
        val tvProductDetails: TextView = itemView.findViewById(R.id.tvProductDetails)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {

        val order = orders[position]
        holder.tvOrderId.text = "Order #${order.orderId}"
        holder.tvOrderDate.text = "Order Date: ${order.date}"

        holder.itemView.setOnClickListener {
            val i = Intent(context, OrderDetailsActivity::class.java)
            context.startActivity(i)
        }

        // STATUS CLICK → BOTTOM SHEET OPEN
        holder.tvStatus.setOnClickListener {
            showCancelReasonDialog()
        }
    }

    override fun getItemCount(): Int = orders.size

    // Function NOW INSIDE Adapter (context available)
    @SuppressLint("MissingInflatedId")
    private fun showCancelReasonDialog() {
        val dialog = BottomSheetDialog(context, R.style.TransparentBottomSheetDialog)
        val view = LayoutInflater.from(context)
            .inflate(R.layout.order_cancel_reason_dialog, null)

        val closeBtn = view.findViewById<ImageView>(R.id.close)
        val recyclerView = view.findViewById<RecyclerView>(R.id.cancelReasonRv)

        recyclerView.layoutManager = LinearLayoutManager(context)

        val reasonList = listOf(
            CancelReasonModel("Ordered by mistake"),
            CancelReasonModel("Delivery is too late"),
            CancelReasonModel("Found cheaper elsewhere"),
            CancelReasonModel("Change of mind"),
            CancelReasonModel("Wrong product selected"),
            CancelReasonModel("Wrong product selected"),
            CancelReasonModel("Wrong product selected")
        )

        val adapter = CancelReasonAdapter(context, reasonList)
        recyclerView.adapter = adapter

        closeBtn.setOnClickListener {
            dialog.dismiss()
        }

        dialog.setContentView(view)
        dialog.show()
    }
}
