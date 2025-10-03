package com.example.sduiversion.Presentation.SDUI.Components


data class RawUIComponent(
    val type: String,
    val id: String? = null,
    val text: String = "",
    val action: String? = null,
    val images: List<String> = emptyList()
)
