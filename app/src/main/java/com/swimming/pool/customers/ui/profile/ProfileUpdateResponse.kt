package com.swimming.pool.customers.ui.profile

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class ProfileUpdateResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null
}