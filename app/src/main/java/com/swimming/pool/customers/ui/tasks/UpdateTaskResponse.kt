package com.swimming.pool.customers.ui.tasks

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName

class UpdateTaskResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null
}