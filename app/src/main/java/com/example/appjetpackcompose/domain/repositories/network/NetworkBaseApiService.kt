package com.example.appjetpackcompose.domain.repositories.network

import arrow.core.Either
import com.example.appjetpackcompose.domain.failures.network.NetworkFailure

interface NetworkBaseApiService {
    suspend fun <T> get(
        url: String,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>

    suspend fun <T> post(
        url: String,
        body: Map<String, Any?>,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> patch(
        url: String,
        body: Map<String, Any?>? = null,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> put(
        url: String,
        body: Map<String, Any?>? = null,
        queryParams: Map<String, String>? = null,
        headers: Map<String, String>? = null,
        isFormData: Boolean = false,
    ): Either<NetworkFailure, T>

    suspend fun <T> delete(
        url: String,
        body: Map<String, Any?>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>

    suspend fun <T> upload(
        url: String,
        file: java.io.File,
        fileName: String,
        data: Map<String, Any?>? = null,
        headers: Map<String, String>? = null,
    ): Either<NetworkFailure, T>
}