package com.swimming.pool.customers.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swimming.pool.repository.CommonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeleteTaskViewModel @Inject constructor(private val repo: CommonRepository) : ViewModel() {
    val deleteResponse = MutableStateFlow<DeleteTaskResponse?>(null)
    val errorResponse = MutableStateFlow<Throwable?>(null)
    val progress = MutableStateFlow(false)

    fun deleteTask(taskId: String) = viewModelScope.launch {
        progress.value = true
        try {
            val response = repo.deleteTask(taskId)
            deleteResponse.value = response
        } catch (e: Exception) {
            errorResponse.value = e
        } finally {
            progress.value = false
        }
    }
}
