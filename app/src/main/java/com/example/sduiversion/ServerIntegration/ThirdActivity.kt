package com.example.sduiversion.ServerIntegration

import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.ActionHandler
import com.example.sduiversion.R

class ThirdActivity : AppCompatActivity(), ActionHandler {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val userInfoContainer = findViewById<LinearLayout>(R.id.dynamicContentContainer)


        UIFactory.loadUserInfoAndCreateUI(this, userInfoContainer)
    }

    override fun handleAction(action: String) {
        when (action) {
            "goBack" -> finish()
        }
    }
}