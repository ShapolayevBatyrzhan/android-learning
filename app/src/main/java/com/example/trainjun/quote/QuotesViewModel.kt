package com.example.trainjun.quote

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.trainjun.TrainJunApp
import java.io.IOException


class QuotesViewModel(
    private val quoteRepository: QuoteRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        QuoteUiState()
    )
    val uiState: StateFlow<QuoteUiState> = _uiState.asStateFlow()

    init {
        onRefreshClick()
    }

    fun onRefreshClick() {
        if (_uiState.value.isLoading) return

        _uiState.update { state ->

            state.copy(
                errorMessage = null,
                isLoading = true
            )
        }

        viewModelScope.launch {
            try {
                val newQuotes = quoteRepository.getQuotes()
                _uiState.update { state ->
                    state.copy(
                        errorMessage = null,
                        quotes = newQuotes,
                        isLoading = false
                    )
                }
            } catch (e: IOException) {
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        errorMessage = "Нет подключения к интернету. Проверьте сеть и попробуйте снова",
                    )
                }
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val app = this[APPLICATION_KEY] as TrainJunApp
                QuotesViewModel(app.container.quoteRepository)
            }
        }
    }
}