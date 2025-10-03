package com.example.sduiversion.Presentation.Activities

import android.os.Bundle
import android.widget.FrameLayout
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.ActionHandler
import com.example.sduiversion.R
import com.example.sduiversion.Presentation.SDUI.Components.RawUIComponent
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.UIComponentFactory
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class SecondActivity : AppCompatActivity(), ActionHandler {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val githubUrl = "https://raw.githubusercontent.com/OlesiaITMO/JSONStorage/main/second_ui.json"

        loadJsonFromUrl(githubUrl)
    }

    private fun loadJsonFromUrl(url: String) {
        val client = OkHttpClient()
        val request = Request.Builder().url(url).build()

        client.newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
            }

            override fun onResponse(call: Call, response: Response) {
                if (response.isSuccessful) {
                    val json = response.body?.string() ?: ""
                    val components = parseUIComponents(json)

                    runOnUiThread {
                        val container = findViewById<FrameLayout>(R.id.dynamicContentContainer)
                        val layout = LinearLayout(this@SecondActivity).apply {
                            orientation = LinearLayout.VERTICAL
                        }

                        components.forEach {
                            val view = UIComponentFactory.createView(
                                it,
                                this@SecondActivity,
                                this@SecondActivity
                            )
                            layout.addView(view)
                        }

                        container.addView(layout)
                    }
                }
            }
        })
    }

    override fun handleAction(action: String) {
        when (action) {
            "goBack" -> finish()
        }
    }

    private fun parseUIComponents(json: String): List<UIComponent> {
        val type = object : TypeToken<List<RawUIComponent>>() {}.type
        val rawList: List<RawUIComponent> = Gson().fromJson(json, type)

        return rawList.mapNotNull {
            when (it.type) {
                "Button" -> it.id?.let { id ->
                    it.action?.let { action ->
                        UIComponent.Button(id, it.text.orEmpty(), action)
                    }
                }
                "TextView" -> it.text?.let { txt -> UIComponent.TextView(txt) }
                "ImageScrollView" -> it.images?.let { imgs -> UIComponent.ImageScrollView(imgs) }
                "CatImageScroll" -> UIComponent.CatImageScroll
                else -> null
            }
        }
    }
}
