package com.example.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.app.QuoteRepository

class FavoritesViewModelFactory( private val repository: QuoteRepository ) : ViewModelProvider.Factory {@Suppress("UNCHECKED_CAST")
override fun <T : ViewModel> create(modelClass: Class<T>): T {
    if (modelClass.isAssignableFrom(FavoritesViewModel::class.java)) {
        return FavoritesViewModel(repository) as T
    }
    throw IllegalArgumentException("Unknown ViewModel class")
}}