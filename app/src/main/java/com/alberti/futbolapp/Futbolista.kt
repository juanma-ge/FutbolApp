package com.juanma.futbolapp

data class Futbolista(
    val id: Long? = null,
    val nombre: String,
    val apellido: String,
    val posicion: String,
    val dorsal: Int,
    val nacionalidad: String,
    val equipoId: Long
)