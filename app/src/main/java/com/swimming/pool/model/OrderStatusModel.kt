package com.swimming.pool.model

class OrderStatusModel (
    val title: String,
    val date: String,
    val state: StatusState
)

enum class StatusState {
    COMPLETED,
    ACTIVE,
    PENDING
}