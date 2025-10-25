package com.example.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.FavoriteQuoteEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


data class MainScreenUiState(
    val quoteText: String = "Завантаження цитати...",
    val quoteAuthor: String = "",
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false // Потрібно буде реалізувати перевірку
)

class MainViewModel(private val repository: QuoteRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(MainScreenUiState())
    val uiState: StateFlow<MainScreenUiState> = _uiState

    init {
        loadNewQuote()
    }

    fun loadNewQuote() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            repository.getRandomQuote().onSuccess { quoteDto ->
                _uiState.value = MainScreenUiState(
                    quoteText = quoteDto.text,
                    quoteAuthor = quoteDto.author,
                    isLoading = false
                )
            }.onFailure {
                _uiState.value = MainScreenUiState(
                    quoteText = "Помилка завантаження. Спробуйте ще раз.",
                    quoteAuthor = "",
                    isLoading = false
                )
            }
        }
    }

    fun toggleFavorite() {
        val currentQuote = uiState.value
        viewModelScope.launch {
            val entity = FavoriteQuoteEntity(
                text = currentQuote.quoteText,
                author = currentQuote.quoteAuthor
            )
            // Тут логіка: якщо вже в улюблених - видалити, якщо ні - додати
            // Для простоти, поки що просто додаємо
            repository.addToFavorites(entity)
            _uiState.value = _uiState.value.copy(isFavorite = true) // Оновити стан
        }
    }
}