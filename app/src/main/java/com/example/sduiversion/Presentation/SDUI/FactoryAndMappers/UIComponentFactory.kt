package com.example.sduiversion.Presentation.SDUI.FactoryAndMappers

import android.content.Intent
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

import android.util.Log
import android.widget.HorizontalScrollView
import android.widget.LinearLayout
import android.widget.ScrollView
import com.example.sduiversion.Presentation.SDUI.CustomView.CustomProgressFishView
import com.example.sduiversion.Presentation.SDUI.Components.UIComponent
import com.example.sduiversion.Presentation.Activities.SecondActivity
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers.ButtonMapper
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers.CatImageScrollMapper
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers.ImageScrollViewMapper
import com.example.sduiversion.Presentation.SDUI.FactoryAndMappers.Mappers.TextViewMapper
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import org.json.JSONArray
import java.io.IOException

object UIComponentFactory {
    fun createView(component: UIComponent, activity: AppCompatActivity, actionHandler: ActionHandler): View {
        return when (component) {
            is UIComponent.Button -> ButtonMapper.map(component, activity, actionHandler)
            is UIComponent.TextView -> TextViewMapper.map(component, activity)
            is UIComponent.ImageScrollView -> ImageScrollViewMapper.map(component, activity)
            is UIComponent.CatImageScroll -> CatImageScrollMapper.map(activity)


            is UIComponent.UserInfo -> TODO()
        }



    }
}
