package com.swimming.pool.customers.ui.tasks

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class TasksSharedViewModel @Inject constructor() : ViewModel() {
   /* private val _allTasks = MutableLiveData<List<TaskListResponse.AllTask>>()
    val allTasks: LiveData<List<TaskListResponse.AllTask>> get() = _allTasks

    private val _todayTasks = MutableLiveData<List<TaskListResponse.TodayTask>>()
    val todayTasks: LiveData<List<TaskListResponse.TodayTask>> get() = _todayTasks

    private val _upcomingTasks = MutableLiveData<List<TaskListResponse.UpcomingTask>>()
    val upcomingTasks: LiveData<List<TaskListResponse.UpcomingTask>> get() = _upcomingTasks*/

    private val _allTasks = MutableStateFlow<List<TaskListResponse.AllTask>>(emptyList())
    val allTasks: StateFlow<List<TaskListResponse.AllTask>> = _allTasks

    private val _todayTasks = MutableStateFlow<List<TaskListResponse.TodayTask>>(emptyList())
    val todayTasks: StateFlow<List<TaskListResponse.TodayTask>> = _todayTasks

    private val _upcomingTasks = MutableStateFlow<List<TaskListResponse.UpcomingTask>>(emptyList())
    val upcomingTasks: StateFlow<List<TaskListResponse.UpcomingTask>> = _upcomingTasks

    fun setTasks(
        all: List<TaskListResponse.AllTask>,
        today: List<TaskListResponse.TodayTask>,
        upcoming: List<TaskListResponse.UpcomingTask>
    ) {
        _allTasks.value = all
        _todayTasks.value = today
        _upcomingTasks.value = upcoming
    }


    // -------------------------
    // Delete event (StateFlow)
    // -------------------------
    val deleteTaskId = MutableStateFlow<String?>(null)

    fun requestDelete(id: String) {
        deleteTaskId.value = id
    }

    fun clearDeleteSignal() {
        deleteTaskId.value = null
    }

    // Edit event (one-shot)
    data class EditTaskData(val id: String, val title: String, val date: String)
    private val _editTaskData = MutableStateFlow<EditTaskData?>(null)
    val editTaskData: StateFlow<EditTaskData?> = _editTaskData

    fun requestEdit(id: String, title: String, date: String) {
        _editTaskData.value = EditTaskData(id, title, date)
    }

    fun clearEditSignal() {
        _editTaskData.value = null
    }
}
