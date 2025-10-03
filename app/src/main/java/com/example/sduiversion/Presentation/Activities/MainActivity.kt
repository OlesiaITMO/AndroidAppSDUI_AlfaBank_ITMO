package com.example.sduiversion.Presentation.Activities

import android.content.Intent
import android.os.Bundle
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.ActionHandler
import com.example.sduiversion.R
import com.example.sduiversion.Presentation.SDUI.Components.RawUIComponent
import com.example.sduiversion.ServerIntegration.ThirdActivity
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.UIComponentFactory
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : AppCompatActivity(), ActionHandler {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val jsonString = loadJsonFromResources()
        val uiComponents = parseJsonToUIComponents(jsonString)

        val container = findViewById<FrameLayout>(R.id.dynamicContentContainer)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }


        uiComponents.forEach { component ->
            val view = UIComponentFactory.createView(component, this, this)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 24
            }
            layout.addView(view, params)
        }

        container.addView(layout)
    }

    override fun handleAction(action: String) {
        when (action) {
            "goBack" -> finish()
            "openSecondScreen" -> {
                val intent = Intent(this, SecondActivity::class.java)
                startActivity(intent)
            }
            "popular" -> { // название с прошлой логики, убирать лениво
                val intent = Intent(this, ThirdActivity::class.java)
                startActivity(intent)
            }

        }
    }

    private fun loadJsonFromResources(): String {
        val inputStream = resources.openRawResource(R.raw.ui_data)
        return inputStream.bufferedReader().use { it.readText() }
    }

    private fun parseJsonToUIComponents(jsonString: String): List<UIComponent> {
        val gson = Gson()
        val type = object : TypeToken<List<RawUIComponent>>() {}.type
        val rawList: List<RawUIComponent> = gson.fromJson(jsonString, type)

        return rawList.mapNotNull { raw ->
            when (raw.type) {
                "Button" -> raw.id?.let { id ->
                    raw.action?.let { action ->
                        UIComponent.Button(id, raw.text, action)
                    }
                }
                "TextView" -> UIComponent.TextView(raw.text)
                "ImageScrollView" -> UIComponent.ImageScrollView(raw.images)
                else -> null
            }
        }
    }
}
