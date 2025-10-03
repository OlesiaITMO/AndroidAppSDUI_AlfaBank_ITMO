package com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers

import android.app.Activity
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import com.bumptech.glide.Glide
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent
import okhttp3.*
import org.json.JSONArray
import java.io.IOException

object CatImageScrollMapper {
    fun map(activity: Activity): View {
        val wrapper = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val scrollView = ScrollView(activity).apply {
            isVerticalScrollBarEnabled = true
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.MATCH_PARENT
            )
        }

        val container = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        scrollView.addView(container)
        wrapper.addView(scrollView)

        val catRequest = Request.Builder()
            .url("https://api.thecatapi.com/v1/images/search?limit=100")
            .build()

        OkHttpClient().newCall(catRequest).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                Log.e("CatImageScroll", "Ошибка загрузки котов", e)
            }

            override fun onResponse(call: Call, response: Response) {
                val json = response.body?.string() ?: return
                val array = JSONArray(json)

                activity.runOnUiThread {
                    for (i in 0 until array.length()) {
                        val url = array.getJSONObject(i).getString("url")
                        val image = ImageView(activity).apply {
                            layoutParams = LinearLayout.LayoutParams(600, 600).apply {
                                marginStart = 60
                                marginEnd = 16
                            }
                            scaleType = ImageView.ScaleType.CENTER_CROP
                        }
                        Glide.with(activity).load(url).into(image)
                        container.addView(image)
                    }
                }
            }
        })

        return wrapper
    }
}
