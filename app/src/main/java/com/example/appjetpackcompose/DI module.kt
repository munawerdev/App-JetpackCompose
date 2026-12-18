package com.example.appjetpackcompose

import com.example.appjetpackcompose.core.utils.AppUrl
import com.example.appjetpackcompose.data.repositories.network.NetworkBaseApiServiceImpl
import com.example.appjetpackcompose.domain.repositories.network.NetworkBaseApiService
import com.example.appjetpackcompose.presentation.hello.HelloInitialParams
import com.example.appjetpackcompose.presentation.hello.HelloNavigator
import android.content.Context
import android.content.pm.ApplicationInfo
import com.google.gson.Gson
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideGson(): Gson = Gson()

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
    }

    @Provides
    @Singleton
    fun provideOkHttpClient(@ApplicationContext context: Context): OkHttpClient =
        OkHttpClient.Builder().apply {
            val isDebuggable = context.applicationInfo.flags and ApplicationInfo.FLAG_DEBUGGABLE != 0
            if (isDebuggable) {
                addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    },
                )
            }
        }.build()

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient, json: Json): Retrofit = Retrofit.Builder()
        .baseUrl(AppUrl.BASE_URL)
        .client(client)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    @Provides
    @Singleton
    fun provideNetworkBaseApiService(
        client: OkHttpClient,
        gson: Gson,
        json: Json,
    ): NetworkBaseApiService = NetworkBaseApiServiceImpl(
        client = client,
        gson = gson,
        json = json,
        baseUrl = AppUrl.BASE_URL,
    )

    @Provides
    @Singleton
    fun provideHelloInitialParams() = HelloInitialParams()

    @Provides
    @Singleton
    fun provideHelloNavigator(): HelloNavigator = object : HelloNavigator {
        override fun goBack() = Unit
        override fun showMessage(message: String) = Unit
    }
}
