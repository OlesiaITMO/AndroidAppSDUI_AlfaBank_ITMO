package com.example.sduiversion.Presentation.SDUI.CustomView

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class CustomProgressFishView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {

    private val fishPaint: Paint //кисть для рисования
    private var progress: Float = 0f //кол-во рыбок

    init {
        fishPaint = Paint().apply {
            isAntiAlias = true
            color = Color.parseColor("#808080")
        }
    }

    fun setProgress(progress: Float) {
        this.progress = progress
        invalidate()
    }


    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val fishWidth = 66f
        val fishHeight = 33f
        val yOffset = 20f

        val maxCount = 8
        val progressCount = (progress * maxCount).toInt()

        for (i in 0 until progressCount) {
            val xPosition = i * (fishWidth + 15)

            val fishRect = RectF(
                xPosition,
                yOffset,
                xPosition + fishWidth,
                yOffset + fishHeight
            )
            canvas.drawOval(fishRect, fishPaint)

            val tailPath = android.graphics.Path().apply {
                moveTo(xPosition + fishWidth - 5f, yOffset + fishHeight / 2)
                lineTo(xPosition + fishWidth + 10f, yOffset)
                lineTo(xPosition + fishWidth + 10f, yOffset + fishHeight)
                close()
            }
            canvas.drawPath(tailPath, fishPaint)
        }
    }


}
