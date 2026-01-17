package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.DealAndOfferModel
import com.swimming.pool.technicians.ui.home.StartServiceActivity

class TodayServiceAdapter (
    val context: Context,
    private val todayList: List<DealAndOfferModel>,
) :
    RecyclerView.Adapter<TodayServiceAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.today_pool_list_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = todayList[position]
        holder.serviceTitle.text = model.text

 holder.startServiceBtn.setOnClickListener {
     val intent = Intent(context, StartServiceActivity::class.java)
     context.startActivity(intent)
 }
    }

    override fun getItemCount(): Int {
        return todayList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val serviceTitle: TextView = itemView.findViewById(R.id.serviceTitle)
        val startServiceBtn: LinearLayout = itemView.findViewById(R.id.startServiceBtn)
    }
}