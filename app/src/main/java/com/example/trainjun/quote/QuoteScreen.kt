package com.example.trainjun.quote

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun QuoteScreen(
    viewModel: QuotesViewModel = viewModel(factory = QuotesViewModel.Factory)
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    QuoteContent(
        uiState = uiState,
        onRefreshClick = viewModel::onRefreshClick
    )
}

@Composable
fun QuoteContent(
    uiState: QuoteUiState,
    onRefreshClick: () -> Unit
) {
    when {
        uiState.isLoading && uiState.quotes.isEmpty() -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        else -> {
            Column(
                modifier = Modifier
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                if (uiState.errorMessage != null) {
                    Text("Ошибка: ${uiState.errorMessage}")
                }

                Button(
                    onClick = onRefreshClick,
                    enabled = !uiState.isLoading
                ) {
                    Text("Обновить")
                }

                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                ) {
                    items(uiState.quotes) { quote ->
                        Text(quote)
                    }
                }
            }
        }
    }
}