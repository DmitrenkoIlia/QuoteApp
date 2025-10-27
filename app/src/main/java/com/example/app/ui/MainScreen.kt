package com.example.app.ui

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.app.MainViewModel

@Composable
fun MainScreen(mainViewModel: MainViewModel, isDarkMode: Boolean) {
    val uiState by mainViewModel.uiState.collectAsState()

    val gradientColors = if (isDarkMode) {
        listOf(Color(0xFF0D1B2A), Color(0xFF000814))
    } else {
        listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(colors = gradientColors)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AnimatedContent(
                targetState = uiState.quoteText,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                }, label = "quoteAnimation"
            ) { text ->
                Text(
                    text = "\"$text\"",
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (uiState.quoteAuthor.isNotEmpty()) {
                Text(
                    text = "- ${uiState.quoteAuthor}",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.align(Alignment.End)
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(onClick = { mainViewModel.loadNewQuote() }) {
                    Icon(
                        Icons.Default.Refresh,
                        contentDescription = "Оновити цитату",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
                IconButton(onClick = { mainViewModel.toggleFavorite() }) {
                    Icon(
                        imageVector = if (uiState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Додати в улюблене",
                        tint = if (uiState.isFavorite) Color.Red else MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}