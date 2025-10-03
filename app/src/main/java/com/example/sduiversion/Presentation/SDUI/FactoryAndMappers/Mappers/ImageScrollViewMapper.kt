package com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers

import android.app.Activity
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.widget.*
import com.bumptech.glide.Glide
import com.example.sduiversion.Presentation.SDUI.CustomView.CustomProgressFishView
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent

object ImageScrollViewMapper {
    fun map(component: UIComponent.ImageScrollView, activity: Activity): View {
        Log.d("ImageScrollViewMapper", "Creating ImageScrollView with ${component.images.size} images")

        val wrapper = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val scrollView = HorizontalScrollView(activity).apply {
            isHorizontalScrollBarEnabled = false
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val linearLayout = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        component.images.forEachIndexed { index, imageUrl ->
            val imageView = ImageView(activity).apply {
                layoutParams = LinearLayout.LayoutParams(400, 400).apply {
                    marginEnd = 24
                }
                scaleType = ImageView.ScaleType.CENTER_CROP
                Glide.with(activity)
                    .load(imageUrl)
                    .into(this)
            }
            Log.d("ImageScrollViewMapper", "Image loaded at index $index: $imageUrl")
            linearLayout.addView(imageView)
        }

        scrollView.addView(linearLayout)
        wrapper.addView(scrollView)

        val progressFishView = CustomProgressFishView(activity).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                100
            )
        }

        val handler = Handler(Looper.getMainLooper())
        var scrollDirection = 1

        val scrollRunnable = object : Runnable {
            override fun run() {
                scrollView.smoothScrollBy(10 * scrollDirection, 0)

                val maxScrollX = (linearLayout.width - scrollView.width).coerceAtLeast(0)
                val currentX = scrollView.scrollX

                val progress = (currentX.toFloat() / maxScrollX.toFloat().coerceAtLeast(1f)).coerceIn(0f, 1f)
                progressFishView.setProgress(progress)

                if (currentX >= maxScrollX) scrollDirection = -1
                if (currentX <= 0) scrollDirection = 1

                handler.postDelayed(this, 100)
            }
        }
        handler.post(scrollRunnable)

        wrapper.addView(progressFishView)

        return wrapper
    }
}
