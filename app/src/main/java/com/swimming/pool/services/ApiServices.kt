package com.swimming.pool.services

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
import retrofit2.http.Body
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiServices {
    @POST("user_registration")
    suspend fun signUp(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body signupBody: SignupBody
    ): SignupResponse

    @POST("user_login")
    suspend fun login(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body loginBody: LoginBody
    ): LoginResponse

    @POST("user_profile")
    suspend fun profile(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body profileBody: ProfileBody
    ): ProfileResponse
    @Multipart
    @POST("user_profile_update")
    suspend fun profileUpdate(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Part("user_id") userIds: RequestBody,
        @Part("user_name") userNames: RequestBody,
        @Part("email") emailIds: RequestBody,
        @Part("phone_number") mobileNumbers: RequestBody,
        @Part("address") address: RequestBody,
        @Part uploadedPIFile: MultipartBody.Part?
        ): ProfileUpdateResponse

    @POST("user_change_password")
    suspend fun changePassword(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body changePasswordBody: ChangePasswordBody
    ): ChangePassResponse

    /*@POST("user_forget_password")
    suspend fun forgetPassword(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Query email: String
    ): ForgetPassResponse*/

   /* @FormUrlEncoded
    @POST("user_forget_password")
    suspend fun forgetPassword(
        @Header("Authorization") token: String,
        @Part("email") email: String
    ): ForgetPassResponse*/

    @FormUrlEncoded
    @POST("user_forget_password")
    suspend fun forgetPassword(
        @Field("email") email: String
    ): ForgetPassResponse

    @FormUrlEncoded
    @POST("user_reset_password")
    suspend fun resetPass(
        @Field("user_id") userId: String,
        @Field("new_password") newPassword: String
    ): ResetPassResponse

    @FormUrlEncoded
    @POST("user_notification")
    suspend fun notification(
        @Field("user_id") userId: String
    ): NotificationResponse

    @FormUrlEncoded
    @POST("delete_user_notification")
    suspend fun deleteNotification(
        @Field("notification_id") notificationId: String,
        @Field("user_id") userId: String
    ): NotiDeleteResponse

    @FormUrlEncoded
    @POST("user_notification_count")
    suspend fun countNotification(
        @Field("user_id") userId: String,
        @Field("notification_id") notificationId: String
    ): NotiCountResponse

    @FormUrlEncoded
    @POST("add_task")
    suspend fun addTask(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Field("user_id") userId: String,
        @Field("name") name: String,
        @Field("date") date: String
    ): AddTaskResponse

    @FormUrlEncoded
    @POST("task_list")
    suspend fun taskList(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Field("user_id") userId: String
    ): TaskListResponse

    @FormUrlEncoded
    @POST("delete_task")
    suspend fun deleteTask(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Field("task_id") taskId: String
    ): DeleteTaskResponse

    @FormUrlEncoded
    @POST("update_task")
    suspend fun updateTask(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Field("task_id") taskId: String,
        @Field("name") name: String,
        @Field("date") date: String
    ): UpdateTaskResponse

    @POST("add_pool_status")
    suspend fun addPoolStatus(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body addPoolStatusBody: AddPoolStatusBody
    ): AddPoolStatusResponse

    @POST("pool_status_list")
    suspend fun poolStatusList(
        @Header("Authorization") token: String = SwimmingPool.encryptedPrefs.bearerToken,
        @Body poolStatusListBody: PoolStatusListBody
    ): PoolStatusListResponse

}
