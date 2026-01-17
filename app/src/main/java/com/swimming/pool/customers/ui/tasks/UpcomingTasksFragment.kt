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

class UpcomingTasksFragment : BaseTasksFragment() {

    companion object {
        fun newInstance() = UpcomingTasksFragment()
    }

  /*  override fun observeTasks() {
        sharedViewModel.upcomingTasks.observe(viewLifecycleOwner) { list ->
            tasksAdapter.submitUpcomingList(list)
        }
    }*/

    override fun observeTasks() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedViewModel.upcomingTasks.collect { list ->
                    tasksAdapter.submitUpcomingList(list)
                }
            }
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_upcoming_tasks, container, false)
    }

}