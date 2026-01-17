package com.swimming.pool.customers.ui.adapters

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.tasks.TaskListResponse

class TasksAdapter(private val onDeleteClick: (String) -> Unit, private val onEditClick: (String, String, String) -> Unit)
    : RecyclerView.Adapter<TasksAdapter.TaskViewHolder>() {

    private val items = mutableListOf<Any>()   // can hold AllTask / TodayTask / UpcomingTask

    fun submitAllList(list: List<TaskListResponse.AllTask>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    fun submitTodayList(list: List<TaskListResponse.TodayTask>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    fun submitUpcomingList(list: List<TaskListResponse.UpcomingTask>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view, onDeleteClick, onEditClick)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val item = items[position]

        when (item) {
            is TaskListResponse.AllTask -> holder.bind(id = item.id.toString(), title = item.name ?: "", date = item.date ?: "")
            is TaskListResponse.TodayTask -> holder.bind(id = item.id.toString(), title = item.name ?: "", date = item.date ?: "")
            is TaskListResponse.UpcomingTask -> holder.bind(id = item.id.toString(), title = item.name ?: "", date = item.date ?: "")
        }
    }

    class TaskViewHolder(itemView: View, private val onDeleteClick: (String) -> Unit,  private val onEditClick: (String, String, String) -> Unit)
        : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTaskName)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        private val imgDelete: ImageView = itemView.findViewById(R.id.imgDelete)
        private val imgEdit: ImageView = itemView.findViewById(R.id.imgEdit)

        fun bind(id: String, title: String, date: String) {
            tvTitle.text = title
            tvDate.text = date

            imgDelete.setOnClickListener {
                Log.w("TasksAdapter", "id          $id")
                onDeleteClick(id)   // <-- Send ID to fragment
            }

            imgEdit.setOnClickListener {
                Log.w("TasksAdapter", "Edit Click → id = $id")
                onEditClick(id, title, date)
            }
        }
    }
}
