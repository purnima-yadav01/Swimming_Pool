package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.TestHistoryModel

class TestHistoryAdapter (

    val context: Context,
    private val todayList: List<TestHistoryModel>,

) : RecyclerView.Adapter<TestHistoryAdapter.ViewHolder>() {

    private var displayedList: List<TestHistoryModel> =
        if (todayList.size > 3) todayList.subList(0, 3) else todayList
    private var expanded = false


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.test_history_layout_recycler, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val model = todayList[position]

    }

    override fun getItemCount(): Int = todayList.size

    fun toggleShowMore() {

        expanded = !expanded
        displayedList = if (expanded) todayList else if (todayList.size > 3) todayList.subList(0, 3) else todayList
        notifyDataSetChanged()

    }

    fun isExpanded(): Boolean = expanded

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    }
}
