package com.example.proyecto_lazycolumn.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.proyecto_lazycolumn.data.model.Juego

@Composable
fun JuegoCard(
    juego: Juego,
    onClick: (Juego) -> Unit
) {
    Card(
        onClick = {
            onClick(juego)
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp)
        ) {
            AsyncImage(
                model = juego.background_image,
                contentDescription = juego.name,
                modifier = Modifier
                    .width(140.dp)
                    .height(80.dp)
                    .clip(
                        RoundedCornerShape(8.dp)
                    ),
                contentScale = ContentScale.Crop
            )
            Spacer(
                modifier = Modifier.width(12.dp)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = juego.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(
                    modifier = Modifier.height(8.dp)
                )
                Text(
                    text = "Lanzamiento: ${juego.released}"
                )
                Spacer(
                    modifier = Modifier.height(8.dp)
                )
                Text(
                    text = "⭐ ${juego.rating}"
                )
            }
        }
    }
}