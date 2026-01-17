package com.swimming.pool.customers.ui.tasks

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.swimming.pool.R
import kotlinx.coroutines.launch

class TodayTasksFragment : BaseTasksFragment() {

    companion object {
        fun newInstance() = TodayTasksFragment()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_today_tasks, container, false)
    }

   /* override fun observeTasks() {
        sharedViewModel.todayTasks.observe(viewLifecycleOwner) { list ->
            tasksAdapter.submitTodayList(list)
        }
    }*/


    override fun observeTasks() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedViewModel.todayTasks.collect { list ->
                    tasksAdapter.submitTodayList(list)
                }
            }
        }
    }
}