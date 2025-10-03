package com.example.sduiversion.ServerIntegration



data class NewsItem(
    val type: String,
    val text: String? = null,
    val sourceUrl: String? = null,
    val picture: String? = null
)

