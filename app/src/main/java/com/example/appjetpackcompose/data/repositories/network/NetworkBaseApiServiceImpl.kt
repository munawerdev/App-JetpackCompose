package com.example.appjetpackcompose.data.repositories.network

import arrow.core.Either
import com.example.appjetpackcompose.domain.failures.network.NetworkFailure
import com.example.appjetpackcompose.domain.repositories.network.NetworkBaseApiService
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.DeserializationStrategy
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NetworkBaseApiServiceImpl @Inject constructor(
    private val client: OkHttpClient,
    private val gson: Gson,
    private val json: Json,
    private val baseUrl: String,
) : NetworkBaseApiService {

    private val jsonMedia = "application/json".toMediaType()

    private class HttpFailureException(val failure: NetworkFailure) :
        Exception(failure.message)

    override suspend fun <T> get(
        url: String,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>?,
        headers: Map<String, String>?,
    ): Either<NetworkFailure, T> = execute {
        val req = Request.Builder()
            .url(buildUrl(url, queryParams))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .get()
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    override suspend fun <T> post(
        url: String,
        body: Map<String, Any?>,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>?,
        headers: Map<String, String>?,
        isFormData: Boolean,
    ): Either<NetworkFailure, T> = execute {
        val req = Request.Builder()
            .url(buildUrl(url, queryParams))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .post(gson.toJson(body).toRequestBody(jsonMedia))
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    override suspend fun <T> patch(
        url: String,
        body: Map<String, Any?>?,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>?,
        headers: Map<String, String>?,
        isFormData: Boolean,
    ): Either<NetworkFailure, T> = execute {
        val req = Request.Builder()
            .url(buildUrl(url, queryParams))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .patch(gson.toJson(body ?: emptyMap<String, Any?>()).toRequestBody(jsonMedia))
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    override suspend fun <T> put(
        url: String,
        body: Map<String, Any?>?,
        responseDeserializer: DeserializationStrategy<T>,
        queryParams: Map<String, String>?,
        headers: Map<String, String>?,
        isFormData: Boolean,
    ): Either<NetworkFailure, T> = execute {
        val req = Request.Builder()
            .url(buildUrl(url, queryParams))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .put(gson.toJson(body ?: emptyMap<String, Any?>()).toRequestBody(jsonMedia))
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    override suspend fun <T> delete(
        url: String,
        responseDeserializer: DeserializationStrategy<T>,
        body: Map<String, Any?>?,
        headers: Map<String, String>?,
    ): Either<NetworkFailure, T> = execute {
        val requestBody = gson.toJson(body ?: emptyMap<String, Any?>()).toRequestBody(jsonMedia)
        val req = Request.Builder()
            .url(buildUrl(url, null))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .delete(requestBody)
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    override suspend fun <T> upload(
        url: String,
        file: java.io.File,
        fileName: String,
        responseDeserializer: DeserializationStrategy<T>,
        data: Map<String, Any?>?,
        headers: Map<String, String>?,
    ): Either<NetworkFailure, T> = execute {
        val filePart = MultipartBody.Part.createFormData(
            "file", fileName, file.asRequestBody(null)
        )
        val multipart = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addPart(filePart)
            .apply { data?.forEach { [k, v] -> addFormDataPart(k, v.toString()) } }
            .build()
        val req = Request.Builder()
            .url(buildUrl(url, null))
            .apply { headers?.forEach { [k, v] -> addHeader(k, v) } }
            .post(multipart)
            .build()
        client.newCall(req).execute().use { resp -> parse(resp, responseDeserializer) }
    }

    private fun buildUrl(path: String, query: Map<String, String>?): String {
        val base = baseUrl.trimEnd('/') + "/" + path.trimStart('/')
        if (query.isNullOrEmpty()) return base
        val qs = query.entries.joinToString("&") { "${it.key}=${it.value}" }
        return "$base?$qs"
    }

    private fun <T> parse(
        response: okhttp3.Response,
        deserializer: DeserializationStrategy<T>,
    ): T {
        if (!response.isSuccessful) {
            throw HttpFailureException(NetworkFailure.Server("HTTP ${response.code}"))
        }
        return json.decodeFromString(deserializer, response.body.string())
    }

    private suspend fun <T> execute(
        block: suspend () -> T,
    ): Either<NetworkFailure, T> = withContext(Dispatchers.IO) {
        try {
            Either.Right(block())
        } catch (_: UnknownHostException) {
            Either.Left(NetworkFailure.NoInternet())
        } catch (_: SocketTimeoutException) {
            Either.Left(NetworkFailure.Timeout())
        } catch (e: IOException) {
            Either.Left(NetworkFailure.NoInternet(e.message ?: "IO error"))
        } catch (e: HttpFailureException) {
            Either.Left(e.failure)
        } catch (e: Exception) {
            Either.Left(NetworkFailure.Unknown(e.message ?: "Unknown error"))
        }
    }
}
