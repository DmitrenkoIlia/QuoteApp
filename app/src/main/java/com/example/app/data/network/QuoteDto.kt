package com.example.app.data.network

import com.google.gson.annotations.SerializedName


data class QuoteDto(
    @SerializedName("q") val text: String,
    @SerializedName("a") val author: String
)