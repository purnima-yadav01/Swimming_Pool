package com.swimming.pool.customers.ui.setting

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class ChangePassResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null
}