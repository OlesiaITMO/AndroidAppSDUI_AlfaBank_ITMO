package com.example.sduiversion.ServerIntegration


import org.json.JSONArray

object NewsParser {
    fun parse(json: String): List<NewsItem> {
        val list = mutableListOf<NewsItem>()
        val jsonArray = JSONArray(json)
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val type = obj.getString("type")
            val text = obj.optString("text", null)
            val sourceUrl = obj.optString("sourceUrl", null)
            val picture = obj.optString("picture", null)
            list.add(NewsItem(type, text, sourceUrl, picture))
        }
        return list
    }
}