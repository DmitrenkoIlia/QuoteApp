package com.example.app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.app.data.FavoriteQuoteEntity
import com.example.app.ui.FavoritesViewModel

@Composable fun FavoritesScreen(favoritesViewModel: FavoritesViewModel) {
    val uiState by favoritesViewModel.uiState.collectAsState()
    if (uiState.quotes.isEmpty()) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Список обраних цитат порожній.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
} else {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(uiState.quotes, key = { it.id }) { quote ->
            FavoriteQuoteItem(
                quote = quote,
                onDelete = { favoritesViewModel.deleteFavorite(quote) }
            )
        }
    }
}
}

@Composable fun FavoriteQuoteItem( quote: FavoriteQuoteEntity, onDelete: () -> Unit ) {
    Card( modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp) ) {
        Column( modifier = Modifier.padding(16.dp) ) {
            Text( text = "\"${quote.text}\"", style = MaterialTheme.typography.bodyLarge )
            Spacer(modifier = Modifier.height(8.dp))
            Row( modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically ) {
                Text( text = "- ${quote.author}", style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic, modifier = Modifier.weight(1f) )
                IconButton(onClick = onDelete) { Icon( imageVector = Icons.Default.Delete, contentDescription = "Видалити цитату", tint = MaterialTheme.colorScheme.error )
            }
            }
        }
    }
}