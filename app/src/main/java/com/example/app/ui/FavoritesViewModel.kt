package com.example.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.data.FavoriteQuoteEntity
import com.example.app.QuoteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


data class FavoritesUiState( val quotes: List<FavoriteQuoteEntity> = emptyList() )
class FavoritesViewModel(private val repository: QuoteRepository) : ViewModel() {
val uiState: StateFlow<FavoritesUiState> = repository.getFavoriteQuotes()
    .map { FavoritesUiState(it) }
    .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = FavoritesUiState()
    )

fun deleteFavorite(quote: FavoriteQuoteEntity) {
    viewModelScope.launch {
        repository.removeFromFavorites(quote)
    }
}}