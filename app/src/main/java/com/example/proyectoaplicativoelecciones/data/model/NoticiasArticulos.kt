package com.example.proyectoaplicativoelecciones.data.model

data class NoticiasArticulos(
    val title: String,
    val description: String?,
    val content: String?,
    val url: String,
    val image: String?,
    val publishedAt: String,
    val source: NoticiasRecurso
)