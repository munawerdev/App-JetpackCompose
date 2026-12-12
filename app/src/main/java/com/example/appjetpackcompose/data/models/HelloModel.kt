package com.example.appjetpackcompose.data.models

import com.google.gson.annotations.SerializedName

data class HelloModel(
    @SerializedName("title") val message: String? = null,
) {
    companion object {
        fun fromJson(map: Map<String, Any?>): HelloModel =
            HelloModel(message = map["title"] as? String)
    }
}