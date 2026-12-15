package com.example.appjetpackcompose

import com.example.appjetpackcompose.core.utils.AppUrl
import com.example.appjetpackcompose.data.repositories.network.NetworkBaseApiServiceImpl
import com.example.appjetpackcompose.domain.repositories.network.NetworkBaseApiService
import com.example.appjetpackcompose.presentation.hello.HelloInitialParams
import com.example.appjetpackcompose.presentation.hello.HelloNavigator
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideGson(): Gson = Gson()

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    @Provides
    @Singleton
    fun provideNetworkBaseApiService(
        client: OkHttpClient,
        gson: Gson,
    ): NetworkBaseApiService = NetworkBaseApiServiceImpl(
        client = client,
        gson = gson,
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
