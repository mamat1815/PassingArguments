package com.afsar.passingarguments

import kotlinx.serialization.Serializable

@Serializable
object Home
@Serializable
data class OrderDetails(
    val productName: String,
    val quantity: Int,
    val price: Int
)