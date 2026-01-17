package com.swimming.pool.customers.ui.adapters

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.CancelReasonModel

class CancelReasonAdapter (
    val context: Context,
    private var reasonList: List<CancelReasonModel>
) : RecyclerView.Adapter<CancelReasonAdapter.ViewHolder>() {

    private var selectedItem = -1

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.cancel_reason_rv, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        val model = reasonList[position]
        holder.reasonTv.text = model.text

        if (selectedItem == position) {
            holder.reasonContainer.setBackgroundResource(R.drawable.blue_bg_btn)
            holder.reasonTv.setTextColor(
                ContextCompat.getColor(context, R.color.white)
            )
        } else {
            holder.reasonContainer.setBackgroundResource(R.drawable.gray_bg)
            holder.reasonTv.setTextColor(
                ContextCompat.getColor(context, R.color.outline_blue)
            )
        }

        holder.itemView.setOnClickListener {
            val previous = selectedItem
            selectedItem = position

            notifyItemChanged(previous)
            notifyItemChanged(selectedItem)
        }
    }

    override fun getItemCount(): Int = reasonList.size

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val reasonTv: TextView = itemView.findViewById(R.id.reasonTv)
        val reasonContainer: ConstraintLayout = itemView.findViewById(R.id.reasonContainer)
    }
}
