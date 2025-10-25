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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.app.MainViewModel

@Composable
fun MainScreen(mainViewModel: MainViewModel = viewModel()) { // Тут буде DI
    val uiState by mainViewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB))
                )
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
            // Анімація зміни тексту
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

            Text(
                text = "- ${uiState.quoteAuthor}",
                style = MaterialTheme.typography.bodyLarge,
                // Виправлено: align працює в ColumnScope, тому .align() тут правильний
                modifier = Modifier.align(Alignment.End)
            )

            Spacer(modifier = Modifier.height(48.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IconButton(onClick = { mainViewModel.loadNewQuote() }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Оновити цитату")
                }
                IconButton(onClick = { mainViewModel.toggleFavorite() }) {
                    Icon(
                        imageVector = if (uiState.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Додати в улюблене",
                        tint = if (uiState.isFavorite) Color.Red else Color.Gray
                    )
                }
            }
        }
    }
}
