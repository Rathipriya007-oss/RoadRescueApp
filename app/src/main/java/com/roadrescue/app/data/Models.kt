package com.roadrescue.app.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Profile(
    val id: String = "",
    val email: String = "",
    val name: String = "",
    val phone: String = "",
    @SerialName("created_at")
    val createdAt: String = ""
)

@Serializable
data class MechanicShopData(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val distance: String = "",
    val rating: Double = 0.0,
    val specialty: String = "",
    @SerialName("is_open")
    val isOpen: Boolean = true,
    val address: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0
)

@Serializable
data class Booking(
    val id: String = "",
    @SerialName("user_id")
    val userId: String = "",
    @SerialName("shop_id")
    val shopId: String = "",
    val status: String = "pending",
    val issue: String = "",
    @SerialName("created_at")
    val createdAt: String = ""
)

@Serializable
data class ChatMessage(
    val id: String = "",
    @SerialName("user_id")
    val userId: String = "",
    val message: String = "",
    @SerialName("is_bot")
    val isBot: Boolean = false,
    @SerialName("created_at")
    val createdAt: String = ""
)
