package com.swimming.pool.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swimming.pool.repository.CommonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@ExperimentalCoroutinesApi
@HiltViewModel
class ResetPassViewModel @Inject constructor(private val repository: CommonRepository) : ViewModel() {
    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator
    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse
    private val _resetPassResponse = MutableStateFlow<ResetPassResponse?>(null)
    val resetPassResponse: StateFlow<ResetPassResponse?> = _resetPassResponse

    fun resetPass(userId: String, newPassword: String) {
        viewModelScope.launch {
            runCatching {
                _progressIndicator.value = true  // Show progress
                withContext(Dispatchers.IO) { repository.resetPass(userId,newPassword) }
            }.onSuccess { response ->
                _resetPassResponse.value = response // Send result to UI
            }.onFailure { error ->
                _errorResponse.value = error  // Handle error
            }.also {
                _progressIndicator.value = false  // Hide progress
            }
        }
    }
}