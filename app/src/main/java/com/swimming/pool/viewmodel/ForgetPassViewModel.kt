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
class ForgetPassViewModel @Inject constructor(private val repository: CommonRepository) : ViewModel() {

    // --- Progress Indicator ---
    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator

    // --- API Success Response ---
    private val _forgetPassResponse = MutableStateFlow<ForgetPassResponse?>(null)
    val forgetPassResponse: StateFlow<ForgetPassResponse?> = _forgetPassResponse

    // --- Error Handling ---
    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse

    fun forgetPass(email: String) {
        viewModelScope.launch {
            _progressIndicator.value = true
            try {
                val response = withContext(Dispatchers.IO) {
                    repository.forgetPassword(email)
                }
                _forgetPassResponse.value = response
            } catch (e: Exception) {
                _errorResponse.value = e
            } finally {
                _progressIndicator.value = false
            }
        }
    }

    // ✅ Clear once handled to avoid re-triggering old data
    fun clearForgetResponse() {
        _forgetPassResponse.value = null
    }

    // ✅ Optional: clear error after showing
    fun clearErrorResponse() {
        _errorResponse.value = null
    }
}