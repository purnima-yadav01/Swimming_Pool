package com.swimming.pool.customers.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swimming.pool.repository.CommonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(private val repo: CommonRepository) : ViewModel() {

    val progressIndicator = MutableStateFlow(false)
    val taskListResponse = MutableStateFlow<TaskListResponse?>(null)
    val errorResponse = MutableStateFlow<Throwable?>(null)

    fun taskList(userId: String) = viewModelScope.launch {
        progressIndicator.value = true
        try {
            val response = repo.taskList(userId)
            taskListResponse.value = response
        } catch (e: Exception) {
            errorResponse.value = e   // ← Throwable stored
        } finally {
            progressIndicator.value = false
        }
    }
}

