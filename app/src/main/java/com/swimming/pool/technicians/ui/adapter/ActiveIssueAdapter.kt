package com.swimming.pool.technicians.ui.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.model.TestHistoryModel
import com.swimming.pool.technicians.ui.home.ActiveViewIssueDetailsActivity

class ActiveIssueAdapter(
    val context: Context,
    private var activeIssueList: List<TestHistoryModel>,
) : RecyclerView.Adapter<ActiveIssueAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.active_issue_layout, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.itemView.setOnClickListener {
            val intent = Intent(context, ActiveViewIssueDetailsActivity::class.java)
            context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
        return activeIssueList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

}