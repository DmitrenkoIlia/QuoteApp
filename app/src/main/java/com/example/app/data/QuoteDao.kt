package com.example.app.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@androidx.room.Dao
interface QuoteDao {
    @androidx.room.Query("SELECT * FROM favorite_quotes ORDER BY id DESC")
    fun getAllFavorites(): Flow<List<FavoriteQuoteEntity>>

    @androidx.room.Insert(onConflict = androidx.room.OnConflictStrategy.REPLACE)
    suspend fun insert(quote: FavoriteQuoteEntity)

    @androidx.room.Delete
    suspend fun delete(quote: FavoriteQuoteEntity)
}