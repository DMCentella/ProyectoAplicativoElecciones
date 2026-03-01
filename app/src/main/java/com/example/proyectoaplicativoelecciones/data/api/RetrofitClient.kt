package com.example.proyectoaplicativoelecciones.data.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitClient {

    private const val BASE_URL = "https://gist.githubusercontent.com/DMCentella/c6fdf1edcc92efc718edfea40ddced15/raw/5eb6c8e381980beb0800c0cf527e9ace884474f1/"
    private const val BASE_URL_NOTICIAS = "https://gnews.io/api/v4/"
    val candidatosApi: CandidatosApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CandidatosApi::class.java)
    }

    val noticiasApi: NoticiasApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_NOTICIAS)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NoticiasApi::class.java)
    }
}