package com.swimming.pool.customers.ui.home

import com.google.gson.annotations.Expose
import com.google.gson.annotations.SerializedName
import java.io.Serializable

class PoolStatusListResponse {

    @SerializedName("success")
    @Expose
    var success: Boolean? = null

    @SerializedName("message")
    @Expose
    var message: String? = null

    @SerializedName("latest")
    @Expose
    var latest: Latest? = null

    @SerializedName("data")
    @Expose
    var data: MutableList<Datum?>? = null

    inner class Latest : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("chlorine")
        @Expose
        var chlorine: String? = null

        @SerializedName("ph")
        @Expose
        var ph: String? = null

        @SerializedName("alkalinity")
        @Expose
        var alkalinity: String? = null

        @SerializedName("temperature")
        @Expose
        var temperature: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null

        @SerializedName("temperature_status")
        @Expose
        var temperatureStatus: String? = null

        @SerializedName("last_tested")
        @Expose
        var lastTested: String? = null
    }

    inner class Datum : Serializable {

        @SerializedName("id")
        @Expose
        var id: Int? = null

        @SerializedName("user_id")
        @Expose
        var userId: Int? = null

        @SerializedName("chlorine")
        @Expose
        var chlorine: String? = null

        @SerializedName("ph")
        @Expose
        var ph: String? = null

        @SerializedName("alkalinity")
        @Expose
        var alkalinity: String? = null

        @SerializedName("temperature")
        @Expose
        var temperature: String? = null

        @SerializedName("temperature_status")
        @Expose
        var temperatureStatus: String? = null

        @SerializedName("date")
        @Expose
        var date: String? = null

        @SerializedName("created_at")
        @Expose
        var createdAt: String? = null

        @SerializedName("updated_at")
        @Expose
        var updatedAt: String? = null
    }
}