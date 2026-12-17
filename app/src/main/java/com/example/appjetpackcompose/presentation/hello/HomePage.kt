package com.example.appjetpackcompose.presentation.hello

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.appjetpackcompose.config.response.ApiResponse

@Composable
fun HelloScreen(
    modifier: Modifier = Modifier,
    viewModel: HelloViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) { viewModel.hello(showLoading = true) }

    HelloScreenContent(
        state = state,
        onRetry = { viewModel.hello(showLoading = true) },
        modifier = modifier,
    )
}


@Composable
fun HelloScreenContent(
    state: HelloState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Title") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
//        containerColor = MaterialTheme.colorScheme.background
//        containerColor = Color.Gray
    ) { innerPadding ->
        Box(
            modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            when (val response = state.response) {
                is ApiResponse.Initial, is ApiResponse.Loading -> {
                    CircularWavyProgressIndicator(Modifier.align(Alignment.Center))

                }

                is ApiResponse.Completed -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text("Success: ${response.data.message ?: "-"}")
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = onRetry) {
                            Text("Reload")
                        }
                    }
                }

                is ApiResponse.Error -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text("Error: ${response.error.message}")
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = onRetry) {
                            Text("Retry")
                        }
                    }
                }
            }
        }
    }
}
