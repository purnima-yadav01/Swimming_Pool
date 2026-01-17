package com.swimming.pool.customers.ui.profile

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
import okhttp3.MultipartBody
import okhttp3.RequestBody
import javax.inject.Inject

@ExperimentalCoroutinesApi
@HiltViewModel
class ProfileUpdateModel @Inject constructor(private val repository: CommonRepository) : ViewModel() {
    private val _progressIndicator = MutableStateFlow(false)
    val progressIndicator: StateFlow<Boolean> = _progressIndicator
    private val _errorResponse = MutableStateFlow<Throwable?>(null)
    val errorResponse: StateFlow<Throwable?> = _errorResponse
    private val _profileUpdateResponse = MutableStateFlow<ProfileUpdateResponse?>(null)
    val profileUpdateResponse: StateFlow<ProfileUpdateResponse?> = _profileUpdateResponse
    fun profileUpdate(userIds: RequestBody, userNames: RequestBody, emailIds: RequestBody,
        mobileNumbers: RequestBody, addresss: RequestBody, uploadedPIFile: MultipartBody.Part?) {
        viewModelScope.launch {
            runCatching {
                _progressIndicator.value = true  // Show progress
                withContext(Dispatchers.IO) { repository.profileUpdate(userIds,userNames,emailIds,mobileNumbers,addresss,uploadedPIFile) }
            }.onSuccess { response ->
                _profileUpdateResponse.value = response // Send result to UI
            }.onFailure { error ->
                _errorResponse.value = error  // Handle error
            }.also {
                _progressIndicator.value = false  // Hide progress
            }
        }
    }
}