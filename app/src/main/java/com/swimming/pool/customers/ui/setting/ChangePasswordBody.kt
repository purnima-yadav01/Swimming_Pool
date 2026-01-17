package com.swimming.pool.customers.ui.setting

import com.google.gson.annotations.SerializedName


class ChangePasswordBody (
    @SerializedName("user_id") val userId: String,
    @SerializedName("old_password") val oldPassword: String,
    @SerializedName("new_password") val newPassword: String,
)