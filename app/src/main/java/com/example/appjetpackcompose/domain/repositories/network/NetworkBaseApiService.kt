package com.example.appjetpackcompose.domain.repositories.network

import arrow.core.Either
import com.example.appjetpackcompose.domain.failures.network.NetworkFailure
import kotlinx.serialization.DeserializationStrategy

interface NetworkBaseApiService {
    suspend fun <T> get(
        url: String,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>

    suspend fun <T> post(
        url: String,
        body: Map<String, Any?>,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> patch(
        url: String,
        body: Map<String, Any?>? = null,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> put(
        url: String,
        body: Map<String, Any?>? = null,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> delete(
        url: String,
        responseDeserializer: DeserializationStrategy<T>,
        body: Map<String, Any?>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>

    suspend fun <T> upload(
        url: String,
        file: java.io.File,
        fileName: String,
        responseDeserializer: DeserializationStrategy<T>,
        data: Map<String, Any?>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>
}
