package com.example.app


import com.example.app.data.QuoteDao
import com.example.app.data.FavoriteQuoteEntity
import com.example.app.data.network.QuoteApiService
import com.example.app.data.network.QuoteDto

class QuoteRepository(private val apiService: QuoteApiService, private val quoteDao: QuoteDao) {


    suspend fun getRandomQuote(): Result<QuoteDto> {
        return try {
            val response = apiService.getRandomQuote()
            if (response.isNotEmpty()) {
                Result.success(response.first())
            } else {
                Result.failure(Exception("Порожня відповідь від API"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    fun getFavoriteQuotes() = quoteDao.getAllFavorites()

    suspend fun addToFavorites(quote: FavoriteQuoteEntity) {
        quoteDao.insert(quote)
    }

    suspend fun removeFromFavorites(quote: FavoriteQuoteEntity) {
        quoteDao.delete(quote)
    }
}