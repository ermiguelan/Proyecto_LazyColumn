package com.example.proyecto_lazycolumn.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto_lazycolumn.data.model.Juego
import com.example.proyecto_lazycolumn.data.network.RetrofitClient
import com.example.proyecto_lazycolumn.ui.components.JuegoCard

@Composable
fun MainScreen() {
    var juegos by remember {
        mutableStateOf<List<Juego>>(emptyList())
    }
    var cargando by remember {
        mutableStateOf(true)
    }
    var error by remember {
        mutableStateOf("")
    }
    var busqueda by remember {
        mutableStateOf("")
    }
    var desplegado by remember {
        mutableStateOf(false)
    }
    var filtroRating by remember {
        mutableStateOf("Todos")
    }
    var filtroGenero by remember {
        mutableStateOf("Todos")
    }
    var desplegadoGenero by remember {
        mutableStateOf(false)
    }
    var juegoSeleccionado by remember {
        mutableStateOf<Juego?>(null)
    }
    LaunchedEffect(Unit) {
        try {
            val pagina1 =
                RetrofitClient.api.obtenerJuegos(
                    "514a47a7b979489fad1659da099e7918",
                    1
                )
            val pagina2 =
                RetrofitClient.api.obtenerJuegos(
                    "514a47a7b979489fad1659da099e7918",
                    2
                )
            val pagina3 =
                RetrofitClient.api.obtenerJuegos(
                    "514a47a7b979489fad1659da099e7918",
                    3
                )
            val pagina4 =
                RetrofitClient.api.obtenerJuegos(
                    "514a47a7b979489fad1659da099e7918",
                    4
                )
            juegos =
                pagina1.results +
                        pagina2.results +
                        pagina3.results +
                        pagina4.results
        } catch (e: Exception) {
            error = e.message ?: "Error"
        }
        cargando = false
    }
    val generosDisponibles =
        listOf("Todos") + juegos
                    .flatMap {
                        it.genres
                    }
                    .map {
                        it.name
                    }
                    .distinct()
                    .sorted()

    val juegosFiltrados =
        juegos.filter {
            val coincideBusqueda =
                it.name.contains(
                    busqueda,
                    ignoreCase = true
                )
            val coincideRating =
                when (filtroRating) {
                    "4.0+" -> it.rating >= 4.0
                    "4.5+" -> it.rating >= 4.5
                    "4.7+" -> it.rating >= 4.7
                    else -> true
                }
            val coincideGenero =
                filtroGenero == "Todos" ||
                        it.genres.any { genero ->
                            genero.name == filtroGenero
                        }
            coincideBusqueda &&
                    coincideRating &&
                    coincideGenero
        }
    when {
        cargando -> {
            Box(
                modifier = Modifier.fillMaxSize()
            ) {
                CircularProgressIndicator()
            }
        }
        error.isNotEmpty() -> {
            Text(
                text = "Error: $error"
            )
        }
        juegos.isEmpty() -> {
            Text(
                text = "No hay juegos"
            )
        }
        else -> {
            Column {
                OutlinedTextField(
                    value = busqueda,
                    onValueChange = {
                        busqueda = it
                    },
                    label = {
                        Text("Buscar juego")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                )
                Box(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Button(
                        onClick = {
                            desplegado = true
                        }
                    ) {
                        Text(
                            text = "Rating: $filtroRating"
                        )
                    }
                    DropdownMenu(
                        expanded = desplegado,
                        onDismissRequest = {
                            desplegado = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text("Todos")
                            },
                            onClick = {
                                filtroRating = "Todos"
                                desplegado = false
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("4.0+")
                            },
                            onClick = {
                                filtroRating = "4.0+"
                                desplegado = false
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("4.5+")
                            },
                            onClick = {
                                filtroRating = "4.5+"
                                desplegado = false
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("4.7+")
                            },
                            onClick = {
                                filtroRating = "4.7+"
                                desplegado = false
                            }
                        )
                    }
                }
                Box(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Button(
                        onClick = {
                            desplegadoGenero = true
                        }
                    ) {
                        Text(
                            text = "Género: $filtroGenero"
                        )
                    }
                    DropdownMenu(
                        expanded = desplegadoGenero,
                        onDismissRequest = {
                            desplegadoGenero = false
                        }
                    ) {
                        generosDisponibles.forEach { genero ->
                            DropdownMenuItem(
                                text = {
                                    Text(genero)
                                },
                                onClick = {
                                    filtroGenero = genero
                                    desplegadoGenero = false
                                }
                            )
                        }
                    }
                }
                Text(
                    text = "Juegos encontrados: ${juegosFiltrados.size}",
                    modifier = Modifier.padding(8.dp)
                )
                LazyColumn {
                    items(
                        juegosFiltrados
                    ) { juego ->
                        JuegoCard(
                            juego = juego,
                            onClick = {
                                juegoSeleccionado = it
                            }
                        )
                    }
                }
                juegoSeleccionado?.let { juego ->
                    AlertDialog(
                        onDismissRequest = {
                            juegoSeleccionado = null
                        },
                        title = {
                            Text(
                                text = juego.name
                            )
                        },
                        text = {
                            Column {
                                Text(
                                    text = "Fecha: ${juego.released}"
                                )
                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )
                                Text(
                                    text = "Rating: ${juego.rating}"
                                )
                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )
                                Text(
                                    text = "ID RAWG: ${juego.id}"
                                )
                                Spacer(
                                    modifier = Modifier.height(8.dp)
                                )
                                Text(
                                    text = "Géneros:"
                                )
                                Text(
                                    text = juego.genres.joinToString {
                                        it.name
                                    }
                                )
                            }
                        },
                        confirmButton = {
                            Button(
                                onClick = {
                                    juegoSeleccionado = null
                                }
                            ) {
                                Text(
                                    text = "Cerrar"
                                )

                            }

                        }

                    )
                }
            }
        }
    }
}