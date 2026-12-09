package com.example.trainjun.quote

data class QuoteUiState(
    val quotes: List<String> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
