package com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers

import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.view.View
import android.widget.TextView
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent

object TextViewMapper {
    fun map(component: UIComponent.TextView, activity: Context): View {
        return TextView(activity).apply {
            text = component.text
            textSize = 18f
            setTextColor(Color.parseColor("#002f6c"))  // Задание тёмно-синего цвета для текста
            setTypeface(null, Typeface.ITALIC)  // Установка курсивного стиля
        }
    }
}
