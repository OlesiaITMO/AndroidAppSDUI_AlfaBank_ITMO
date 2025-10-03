package com.example.sduiversion.Models


data class UserInfo(
    val name: String,
    val personID: String,
    val groupID: String,
    val platform: String,
    val currentPoints: Int,
    val currentAdditionalPoints: Int,
    val labs: String?,
    val estimatedScore: Int
)
