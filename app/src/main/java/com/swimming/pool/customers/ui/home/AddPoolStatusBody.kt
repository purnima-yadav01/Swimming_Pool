package com.swimming.pool.customers.ui.home

import com.google.gson.annotations.SerializedName

class AddPoolStatusBody (
    @SerializedName("user_id") val userId: String,
    @SerializedName("chlorine") val chlorine: String,
    @SerializedName("ph") val ph: String,
    @SerializedName("alkalinity") val alkalinity: String,
    @SerializedName("date") val date: String,
    @SerializedName("temperature") val temperature: String,
)