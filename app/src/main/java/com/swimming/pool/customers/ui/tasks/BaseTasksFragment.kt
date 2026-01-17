package com.swimming.pool.customers.ui.tasks

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.swimming.pool.R
import com.swimming.pool.customers.ui.adapters.TasksAdapter
import kotlin.getValue

abstract class BaseTasksFragment : Fragment() {
    protected val sharedViewModel: TasksSharedViewModel by activityViewModels()
    protected lateinit var tasksAdapter: TasksAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        // ✅ Correct - initialize once WITH delete callback
        tasksAdapter = TasksAdapter(
            onDeleteClick = { taskId ->
                // sharedViewModel Best Method follow MVVM Architecture (Loose Coupling)
                sharedViewModel.requestDelete(taskId)

                Log.w("deleteTask", "BaseFragment → Sent taskId = $taskId")

            // Tight Coupling Worst Method Not follow MVVM Architecture
                //(parentFragment  as? TasksFragment)?.deleteTask(taskId)
                //Log.w("deleteTask", "BaseFragment → taskId = $taskId")
            },
            onEditClick = { id, title, date ->
                // sharedViewModel Best Method follow MVVM Architecture (Loose Coupling)
                sharedViewModel.requestEdit(id, title, date)

                Log.w("BaseTasksFragment", "Requested edit -> $id")

            // Tight Coupling Worst Method Not follow MVVM Architecture
                ////(parentFragment as? TasksFragment)?.showEditTaskPopup(id, title, date)
            }
        )

        val rv = view.findViewById<RecyclerView>(R.id.rvTasks)
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = tasksAdapter

        observeTasks()
    }

    abstract fun observeTasks()
}