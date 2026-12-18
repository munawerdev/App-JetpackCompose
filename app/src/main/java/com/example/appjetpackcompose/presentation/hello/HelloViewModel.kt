package com.example.appjetpackcompose.presentation.hello

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appjetpackcompose.config.response.ApiResponse
import com.example.appjetpackcompose.core.utils.AppUrl
import com.example.appjetpackcompose.data.models.HelloModel
import com.example.appjetpackcompose.domain.repositories.network.NetworkBaseApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HelloViewModel @Inject constructor(
    private val networkRepository: NetworkBaseApiService,
    private val initialParams: HelloInitialParams,
    private val navigator: HelloNavigator,
) : ViewModel() {

    private val _state = MutableStateFlow(HelloState.initial(initialParams))
    val state: StateFlow<HelloState> = _state.asStateFlow()

    fun hello(showLoading: Boolean = false) {
        if (showLoading) {
            _state.value = _state.value.copyWith(response = ApiResponse.Loading)
        }
        viewModelScope.launch {
            val result: ApiResponse<HelloModel> = networkRepository
                .get(
                    url = AppUrl.HELLO,
                    responseDeserializer = HelloModel.serializer(),
                )
                .fold(
                    ifLeft = { l -> ApiResponse.Error(l) },
                    ifRight = { r -> ApiResponse.Completed(r) },
                )
            _state.value = _state.value.copyWith(response = result)
        }
    }
}
