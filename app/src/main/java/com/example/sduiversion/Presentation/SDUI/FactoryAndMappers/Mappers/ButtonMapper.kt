package com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.view.View
import android.widget.Button
import com.example.sduiversion.Presentation.Activities.SecondActivity
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.ActionHandler

object ButtonMapper {
    @SuppressLint("WrongConstant")
    fun map(component: UIComponent.Button, activity: Context, actionHandler: ActionHandler): View {
        return Button(activity).apply {

            text = component.text
            setTextColor(Color.parseColor("#002f6c"))
            setTypeface(null, Typeface.ITALIC or Typeface.BOLD)
            id = View.generateViewId()
            setOnClickListener {
                when (component.action) {
                    "openSecondScreen" -> {
                        val intent = Intent(activity, SecondActivity::class.java)
                        activity.startActivity(intent)
                    }
                    else -> {
                        actionHandler.handleAction(component.action)
                    }
                }
            }
        }
    }
}
