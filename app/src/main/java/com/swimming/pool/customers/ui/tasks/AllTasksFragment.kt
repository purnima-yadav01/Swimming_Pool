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

class AllTasksFragment : BaseTasksFragment() {

    companion object {
        fun newInstance() = AllTasksFragment()
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_all_tasks, container, false)
    }

/*    override fun observeTasks() {
        sharedViewModel.allTasks.observe(viewLifecycleOwner) { list ->
            tasksAdapter.submitAllList(list)
        }
    }*/

    override fun observeTasks() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                sharedViewModel.allTasks.collect { list ->
                    tasksAdapter.submitAllList(list)
                }
            }
        }
    }
}