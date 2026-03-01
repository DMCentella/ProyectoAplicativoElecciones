package com.example.proyectoaplicativoelecciones.data.api

import com.example.proyectoaplicativoelecciones.data.model.CandidatoResponse
import retrofit2.http.GET

interface CandidatosApi {
    @GET("configs.json")
    suspend fun getCandidatos(): List<CandidatoResponse>
}