package com.example.proyecto_lazycolumn.data.network

import com.example.proyecto_lazycolumn.data.model.JuegosResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("games")
    suspend fun obtenerJuegos(
        @Query("key") apiKey: String,
        @Query("page") page: Int
    ): JuegosResponse

}