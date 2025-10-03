package com.example.sduiversion.ServerIntegration


import android.content.Context
import android.widget.LinearLayout
import android.animation.ObjectAnimator
import androidx.appcompat.app.AppCompatActivity


object UIFactory {

    private val apiClient = ApiClient()
    fun loadUserInfoAndCreateUI(context: Context, userInfoContainer: LinearLayout) {
        apiClient.loadData("https://alfa-itmo.ru/server/v1/me", { userJson ->

            val userInfo = UserInfoParser.parse(userJson)

            (context as? AppCompatActivity)?.runOnUiThread {
                val userInfoTextView = UIHelper.createTextView(context, userInfo)
                val scrollView = UIHelper.createScrollView(context, userInfoTextView)
                userInfoContainer.addView(scrollView)

                val fadeInAnimator = ObjectAnimator.ofFloat(userInfoTextView, "alpha", 0f, 1f).apply {
                    duration = 1000
                }
                fadeInAnimator.start()
            }

            apiClient.loadData("https://alfa-itmo.ru/server/v1/storage/bdui-news", { newsJson ->
                val newsItems = NewsParser.parse(newsJson)

                (context as? AppCompatActivity)?.runOnUiThread {
                    newsItems.forEach { item ->
                        val textView = UIHelper.createNewsTextView(context, item)
                        val scroll = UIHelper.createNewsScrollView(context, textView)
                        userInfoContainer.addView(scroll)
                    }
                }
            }, { newsError -> newsError.printStackTrace() })

        }, { error -> error.printStackTrace() })
    }


}