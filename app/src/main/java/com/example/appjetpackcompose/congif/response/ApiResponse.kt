package com.example.appjetpackcompose.congif.response

import com.example.appjetpackcompose.domain.failures.network.NetworkFailure

sealed class ApiResponse<out T> {
    data object Initial : ApiResponse<Nothing>()
    data object Loading : ApiResponse<Nothing>()
    data class Completed<T>(val data: T) : ApiResponse<T>()
    data class Error(val error: NetworkFailure) : ApiResponse<Nothing>()
}

// Convenience helpers to keep parity with the Dart version
fun <T> ApiResponse<T>.dataOrNull(): T? = (this as? ApiResponse.Completed)?.data
fun ApiResponse<*>.status(): Status = when (this) {
    is ApiResponse.Initial -> Status.INITIAL
    is ApiResponse.Loading -> Status.LOADING
    is ApiResponse.Completed -> Status.COMPLETED
    is ApiResponse.Error -> Status.ERROR
}