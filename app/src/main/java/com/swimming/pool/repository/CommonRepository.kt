package com.swimming.pool.repository

import com.swimming.pool.application.SwimmingPool
import com.swimming.pool.customers.ui.home.AddPoolStatusBody
import com.swimming.pool.customers.ui.home.AddPoolStatusResponse
import com.swimming.pool.customers.ui.home.PoolStatusListResponse
import com.swimming.pool.customers.ui.profile.ProfileBody
import com.swimming.pool.customers.ui.profile.ProfileResponse
import com.swimming.pool.customers.ui.profile.ProfileUpdateResponse
import com.swimming.pool.customers.ui.setting.ChangePassResponse
import com.swimming.pool.customers.ui.setting.ChangePasswordBody
import com.swimming.pool.customers.ui.tasks.AddTaskResponse
import com.swimming.pool.customers.ui.tasks.DeleteTaskResponse
import com.swimming.pool.customers.ui.tasks.PoolStatusListBody
import com.swimming.pool.customers.ui.tasks.TaskListResponse
import com.swimming.pool.customers.ui.tasks.UpdateTaskResponse
import com.swimming.pool.services.ApiServices
import com.swimming.pool.viewmodel.ForgetPassResponse
import com.swimming.pool.viewmodel.LoginBody
import com.swimming.pool.viewmodel.LoginResponse
import com.swimming.pool.viewmodel.NotiCountResponse
import com.swimming.pool.viewmodel.NotiDeleteResponse
import com.swimming.pool.viewmodel.NotificationResponse
import com.swimming.pool.viewmodel.ResetPassResponse
import com.swimming.pool.viewmodel.SignupBody
import com.swimming.pool.viewmodel.SignupResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import javax.inject.Inject

class CommonRepository @Inject constructor(private val services: ApiServices) {
    suspend fun signUp(signupBody: SignupBody): SignupResponse {
        return services.signUp(SwimmingPool.Companion.encryptedPrefs.graphToken,signupBody)
    }
    suspend fun login(loginBody: LoginBody): LoginResponse {
        return services.login(SwimmingPool.Companion.encryptedPrefs.graphToken,loginBody)
    }

    suspend fun profile(profileBody: ProfileBody): ProfileResponse {
        return services.profile(SwimmingPool.Companion.encryptedPrefs.graphToken,profileBody)
    }

    suspend fun profileUpdate(userIds: RequestBody, userNames: RequestBody, emailIds: RequestBody, mobileNumbers: RequestBody,
                              addresss: RequestBody, uploadedPIFile: MultipartBody.Part?): ProfileUpdateResponse {
        return services.profileUpdate(SwimmingPool.Companion.encryptedPrefs.graphToken,userIds,userNames,emailIds,mobileNumbers,addresss,uploadedPIFile)
    }

    suspend fun changePassword(changePasswordBody: ChangePasswordBody): ChangePassResponse {
        return services.changePassword(SwimmingPool.Companion.encryptedPrefs.graphToken,changePasswordBody)
    }

    suspend fun forgetPassword(email: String): ForgetPassResponse {
        val token = SwimmingPool.Companion.encryptedPrefs.bearerToken
        return services.forgetPassword( email)
    }

    suspend fun resetPass(userId: String, newPassword: String): ResetPassResponse {
        val token = SwimmingPool.Companion.encryptedPrefs.bearerToken
        return services.resetPass( userId,newPassword)
    }

    suspend fun notification(userId: String): NotificationResponse {
        val token = SwimmingPool.Companion.encryptedPrefs.bearerToken
        return services.notification( userId)
    }

    suspend fun deleteNotification(notificationId: String, userId: String): NotiDeleteResponse {
        val token = SwimmingPool.Companion.encryptedPrefs.bearerToken
        return services.deleteNotification( notificationId,userId)
    }

    suspend fun countNotification(userId: String, notificationId: String): NotiCountResponse {
        val token = SwimmingPool.Companion.encryptedPrefs.bearerToken
        return services.countNotification( userId, notificationId)
    }

    suspend fun addTask(userId: String, name: String, date: String): AddTaskResponse {
        return services.addTask(SwimmingPool.Companion.encryptedPrefs.graphToken,userId,name,date)
    }

    suspend fun taskList(userId: String): TaskListResponse {
        return services.taskList(SwimmingPool.Companion.encryptedPrefs.graphToken,userId)
    }

    suspend fun deleteTask(taskId: String): DeleteTaskResponse {
        return services.deleteTask(SwimmingPool.Companion.encryptedPrefs.graphToken,taskId)
    }

    suspend fun updateTask(taskId: String, name: String, date: String): UpdateTaskResponse {
        return services.updateTask(SwimmingPool.Companion.encryptedPrefs.graphToken,taskId,name,date)
    }

    suspend fun addPoolStatus(addPoolStatusBody: AddPoolStatusBody): AddPoolStatusResponse {
        return services.addPoolStatus(SwimmingPool.Companion.encryptedPrefs.graphToken,addPoolStatusBody)
    }

    suspend fun poolStatusList(poolStatusListBody: PoolStatusListBody): PoolStatusListResponse {
        return services.poolStatusList(SwimmingPool.Companion.encryptedPrefs.graphToken,poolStatusListBody)
    }
}