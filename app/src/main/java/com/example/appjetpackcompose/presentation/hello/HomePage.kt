package com.example.appjetpackcompose.presentation.hello

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appjetpackcompose.config.response.ApiResponse

@Composable
fun HelloScreen(
    viewModel: HelloViewModel = hiltViewModel(),
    onBack: () -> Unit = {},
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.hello(showLoading = true)
    }

    Box(Modifier.fillMaxSize()) {
        when (val resp = state.response) {
            is ApiResponse.Initial, is ApiResponse.Loading -> {
                CircularProgressIndicator(Modifier.align(Alignment.Center))
            }

            is ApiResponse.Completed -> {
                Column(
                    Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Success: ${resp.data.message ?: "-"}")
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { viewModel.hello(showLoading = true) }) {
                        Text("Reload")
                    }
                }
            }

            is ApiResponse.Error -> {
                Column(
                    Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Error: ${resp.error.message}")
                    Spacer(Modifier.height(16.dp))
                    Button(onClick = { viewModel.hello(showLoading = true) }) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}