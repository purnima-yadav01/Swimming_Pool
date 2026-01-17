package com.swimming.pool.customers.ui.profile

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName


class ProfileResponse {

    @SerializedName("success")
    @Expose
    var success: String? = null

    @SerializedName("message")
    @Expose
    var message: String? = null

    @SerializedName("data")
    @Expose
    var data: Data? = null
    inner class Data {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("image")
        @Expose
        var image: String? = null

        @SerializedName("name")
        @Expose
        var name: String? = null

        @SerializedName("email")
        @Expose
        var email: String? = null

        @SerializedName("password")
        @Expose
        var password: String? = null

        @SerializedName("user_type")
        @Expose
        var userType: Int? = null

        @SerializedName("phone_number")
        @Expose
        var phoneNumber: String? = null

        @SerializedName("alternate_phone")
        @Expose
        var alternatePhone: String? = null

        @SerializedName("address")
        @Expose
        var address: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }
}