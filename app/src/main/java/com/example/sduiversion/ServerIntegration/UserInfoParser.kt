package com.example.sduiversion.ServerIntegration


import com.example.sduiversion.Models.UserInfo
import org.json.JSONObject
object UserInfoParser {

    fun parse(json: String): UserInfo {
        val jsonObject = JSONObject(json)
        val info = jsonObject.getJSONObject("Info")

        return UserInfo(
            name = info.getString("name"),
            personID = info.getString("personID"),
            groupID = info.getString("groupID"),
            platform = info.getString("platform"),
            currentPoints = jsonObject.getInt("currentPoints"),
            currentAdditionalPoints = jsonObject.getInt("currentAdditionalPoints"),
            labs = jsonObject.optString("labs", null),
            estimatedScore = jsonObject.getInt("estimatedScore")
        )
    }
}
