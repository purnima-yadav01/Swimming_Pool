package com.swimming.pool.data


data class ServiceHistoryModel(
    val date: String,
    val technician: String,
    val chemicals: String,
    val poolName: String,
    val status: String,
    val invoiceNo: String
)
