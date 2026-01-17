package com.swimming.pool.data

data class InvoiceModel(
    val invoiceNumber: String,
    val date: String,
    val customerName: String,
    val poolName: String,
    val status: String
)
