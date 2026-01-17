package com.swimming.pool.data

data class Product(
    val name: String,
    val price: String,
    val imageRes: Int  ,    // drawable resource id
    val description: String,
    var isWishlisted: Boolean = false
)
