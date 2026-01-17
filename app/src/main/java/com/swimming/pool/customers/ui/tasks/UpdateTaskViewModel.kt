package com.swimming.pool.customers.ui.tasks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swimming.pool.repository.CommonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class UpdateTaskViewModel @Inject constructor(private val repository: CommonRepository) : ViewModel() {

    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator

    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse

    private val _updateTaskResponse = MutableStateFlow<UpdateTaskResponse?>(null)
    val updateTaskResponse: StateFlow<UpdateTaskResponse?> = _updateTaskResponse

    fun updateTask(taskId: String, name: String, date: String) {
        viewModelScope.launch {
            _progressIndicator.value = true

            try {
                val response = withContext(Dispatchers.IO) {
                    repository.updateTask(taskId, name, date)
                }

                _updateTaskResponse.value = response
                _errorResponse.value = null

            } catch (e: Throwable) {
                _errorResponse.value = e
            } finally {
                _progressIndicator.value = false
            }
        }
    }
}

