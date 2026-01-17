package com.swimming.pool.customers.ui.adapters

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.swimming.pool.customers.ui.tasks.AllTasksFragment
import com.swimming.pool.customers.ui.tasks.TodayTasksFragment
import com.swimming.pool.customers.ui.tasks.UpcomingTasksFragment


class TasksPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AllTasksFragment()
            1 -> TodayTasksFragment()
            else -> UpcomingTasksFragment()
        }
    }
}
