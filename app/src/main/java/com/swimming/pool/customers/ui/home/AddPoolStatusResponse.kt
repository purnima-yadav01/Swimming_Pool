package com.swimming.pool.customers.ui.home

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class AddPoolStatusResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null
}