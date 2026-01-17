package com.swimming.pool.viewmodel

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class NotiDeleteResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null
}