package com.swimming.pool.data

data class Review(
    val rating: Int,
    val date: String,
    val reviewText: String,
    val reviewerName: String,
    val productImage: Int,
    val reviewImages: List<Int>
)