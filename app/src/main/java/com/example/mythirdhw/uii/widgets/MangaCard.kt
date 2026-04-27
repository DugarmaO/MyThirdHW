package com.example.mythirdhw.uii.widgets

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.mythirdhw.model.Manga

@Composable
fun MangaCard(
    manga: Manga,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        Text(manga.title, fontWeight = FontWeight.Bold)
        Text("Жанр: ${manga.genre}")
        Text("Рейтинг: ${manga.rating}")
    }
    HorizontalDivider()
}