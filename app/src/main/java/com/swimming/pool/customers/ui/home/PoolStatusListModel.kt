package com.swimming.pool.customers.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swimming.pool.repository.CommonRepository
import com.swimming.pool.customers.ui.tasks.PoolStatusListBody
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class PoolStatusListModel @Inject constructor(private val repository: CommonRepository) :
    ViewModel() {
    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator
    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse
    private val _poolStatusListResponse = MutableStateFlow<PoolStatusListResponse?>(null)
    val poolStatusListResponse: StateFlow<PoolStatusListResponse?> = _poolStatusListResponse

    fun poolStatusList(poolStatusListBody: PoolStatusListBody) {

        viewModelScope.launch {

            _progressIndicator.value = true  // ✅ Always start with showing loader

            try {

                val response = withContext(Dispatchers.IO) {

                    repository.poolStatusList(poolStatusListBody)

                }

                _poolStatusListResponse.value = response   // ✅ Emit successful response

                _errorResponse.value = null        // Clear old errors

            } catch (e: Throwable) {
                _errorResponse.value = e           // ✅ Emit error

            } finally {
                _progressIndicator.value = false   // ✅ Always hide loader
            }
        }
    }
}
