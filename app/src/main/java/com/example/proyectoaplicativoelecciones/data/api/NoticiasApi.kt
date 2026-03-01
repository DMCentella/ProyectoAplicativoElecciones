package com.example.proyectoaplicativoelecciones.data.api
import retrofit2.http.GET
import retrofit2.http.Query
import com.example.proyectoaplicativoelecciones.data.model.NoticiasResponse

interface NoticiasApi {

    @GET("search")
    suspend fun getNoticias(
        @Query("q") query: String,
        @Query("lang") lang: String = "es",
        @Query("country") country: String = "pe",
        @Query("max") max: Int = 10,
        @Query("apikey") apiKey: String
    ): NoticiasResponse
}