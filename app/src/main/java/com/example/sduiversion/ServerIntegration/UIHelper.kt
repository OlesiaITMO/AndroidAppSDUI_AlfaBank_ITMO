package com.example.sduiversion.ServerIntegration

import android.animation.ObjectAnimator
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.method.LinkMovementMethod
import android.util.Log
import android.view.View
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide


object UIHelper {


    fun createTextView(context: Context, userInfo: com.example.sduiversion.Models.UserInfo): TextView {
        return TextView(context).apply {
            text = """
                📛 Name: ${userInfo.name}
                🆔 PersonID: ${userInfo.personID}
                🏷 GroupID: ${userInfo.groupID}
                🌐 Platform: ${userInfo.platform}
                💎 Current Points: ${userInfo.currentPoints}
                🏆 Estimated Score: ${userInfo.estimatedScore}
            """.trimIndent()
            textSize = 18f
            setTextColor( Color.parseColor("#002f6c"))
            setPadding(20, 20, 20, 20)
            typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
        }
    }

    fun createScrollView(context: Context, userInfoTextView: TextView): ScrollView {
        val scrollView = ScrollView(context).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val wrapperLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.TRANSPARENT)
            background = GradientDrawable().apply {
                setStroke(4, Color.WHITE)
                setCornerRadius(16f)
            }
            addView(userInfoTextView)
        }

        val fadeInAnimator = ObjectAnimator.ofFloat(userInfoTextView, "alpha", 0f, 1f).apply {
            duration = 1000
        }
        fadeInAnimator.start()

        scrollView.addView(wrapperLayout)
        return scrollView
    }


    fun createNewsTextView(context: Context, newsItem: NewsItem): View {
        return when (newsItem.type) {
            "TextView" -> {
                TextView(context).apply {
                    text = newsItem.text ?: "Новость"
                    textSize = 17f
                    setTextColor(Color.parseColor("#002f6c"))
                    setPadding(24, 24, 24, 24)
                    typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                }
            }

            "news" -> {
                TextView(context).apply {
                    text = "Сайт университета"
                    textSize = 17f
                    setTextColor(Color.parseColor("#002f6c"))
                    setPadding(24, 24, 24, 24)
                    typeface = Typeface.create("sans-serif-medium", Typeface.NORMAL)
                    movementMethod = LinkMovementMethod.getInstance()

                    setOnClickListener {
                        newsItem.sourceUrl?.let { url ->
                            Log.d("NewsItem", "Opening URL: $url")
                            val webView = WebView(context).apply {
                                settings.javaScriptEnabled = true
                                settings.userAgentString = "Mozilla/5.0 ..."
                                webViewClient = object : WebViewClient() {
                                    override fun onReceivedError(view: WebView?, request: WebResourceRequest?, error: WebResourceError?) {
                                        Toast.makeText(context, "Ошибка загрузки", Toast.LENGTH_SHORT).show()
                                    }
                                }
                                loadUrl(url)
                            }

                            Dialog(context).apply {
                                setContentView(webView)
                                setCancelable(true)
                                show()
                            }
                        }
                    }
                }
            }

            "image" -> {
                ImageView(context).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        600
                    ).apply {
                        setMargins(24, 0, 24, 24)
                    }

                    scaleType = ImageView.ScaleType.CENTER_CROP

                    Glide.with(context)
                        .load(newsItem.picture)
                        .placeholder(android.R.drawable.progress_indeterminate_horizontal)
                        .error(android.R.drawable.stat_notify_error)
                        .into(this)
                }
            }

            else -> {
                TextView(context).apply {
                    text = "Неизвестный тип контента"
                    setTextColor(Color.RED)
                }
            }
        }
    }


    fun createNewsScrollView(context: Context, newsView: View): ScrollView {
        val scrollView = ScrollView(context).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val wrapperLayout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.TRANSPARENT)
            background = GradientDrawable().apply {
                setStroke(3, Color.LTGRAY)
                setCornerRadius(12f)
            }
            addView(newsView)
        }

        val fadeInAnimator = ObjectAnimator.ofFloat(newsView, "alpha", 0f, 1f).apply {
            duration = 800
        }
        fadeInAnimator.start()

        scrollView.addView(wrapperLayout)
        return scrollView
    }
}