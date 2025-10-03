package com.example.sduiversion.Presentation.SDUI.Components

sealed class UIComponent {
    data class Button(val id: String, val text: String, val action: String) : UIComponent()
    data class TextView(val text: String) : UIComponent()
    data class ImageScrollView(val images: List<String>) : UIComponent()
    object CatImageScroll : UIComponent()


    data class UserInfo(
        val name: String,
        val personID: String,
        val groupID: String,
        val platform: String,
        val currentPoints: Int,
        val estimatedScore: Int
    ) : UIComponent()
}
