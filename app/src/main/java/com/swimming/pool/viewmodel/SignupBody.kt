package com.swimming.pool.viewmodel

import com.google.gson.annotations.SerializedName


class SignupBody (
    @SerializedName("user_name") val username: String,
    @SerializedName("email") val email: String,
    @SerializedName("password") val password: String,
    @SerializedName("phone_number") val phoneNumber: String
)