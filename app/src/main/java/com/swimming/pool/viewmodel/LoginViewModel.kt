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
class LoginViewModel @Inject constructor(private val repository: CommonRepository) : ViewModel() {
    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator
    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse
    private val _loginResponse = MutableStateFlow<LoginResponse?>(null)
    val loginResponse: StateFlow<LoginResponse?> = _loginResponse

    fun login(loginBody: LoginBody) {
        viewModelScope.launch {
            _progressIndicator.value = true  // ✅ Always start with showing loader
            try {
                val response = withContext(Dispatchers.IO) {
                    repository.login(loginBody)
                }
                _loginResponse.value = response   // ✅ Emit successful response
                _errorResponse.value = null        // Clear old errors
            } catch (e: Throwable) {
                _errorResponse.value = e           // ✅ Emit error
            } finally {
                _progressIndicator.value = false   // ✅ Always hide loader
            }
        }
    }
}