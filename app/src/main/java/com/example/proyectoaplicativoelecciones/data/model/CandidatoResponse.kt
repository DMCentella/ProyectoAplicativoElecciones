package com.example.proyectoaplicativoelecciones.data.model

data class CandidatoResponse(
    val id: String,
    val partidoPolitico: String,
    val logoPartido: String,
    val resumenPlanGobierno: String,
    val planGobierno: String,
    val candidatoPresidencial: CandidatoPresidencial,
    val vicepresidente1: Vicepresidente,
    val vicepresidente2: Vicepresidente)
