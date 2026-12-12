package com.example.appjetpackcompose.presentation.hello

import com.example.appjetpackcompose.config.response.ApiResponse
import com.example.appjetpackcompose.data.models.HelloModel

data class HelloState(
    val response: ApiResponse<HelloModel> = ApiResponse.Initial,
) {
    companion object {
        fun initial(initialParams: HelloInitialParams): HelloState =
            HelloState(response = ApiResponse.Initial)
    }

    fun copyWith(response: ApiResponse<HelloModel>? = null): HelloState =
        copy(response = response ?: this.response)
}