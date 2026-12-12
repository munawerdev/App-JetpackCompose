package com.example.appjetpackcompose

import com.example.appjetpackcompose.presentation.hello.HelloInitialParams
import com.example.appjetpackcompose.presentation.hello.HelloNavigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HelloModule {
    @Provides
    @Singleton
    fun provideHelloInitialParams() = HelloInitialParams()

    // Navigator is provided at the screen level via a CompositionLocal / factory,
    // but if you want a global no-op fallback:
    @Provides
    @Singleton
    fun provideHelloNavigator(): HelloNavigator = object : HelloNavigator {
        override fun goBack() = Unit
        override fun showMessage(message: String) = Unit
    }
}