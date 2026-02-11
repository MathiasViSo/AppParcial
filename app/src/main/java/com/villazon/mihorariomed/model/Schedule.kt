package com.villazon.mihorariomed.model

data class Schedule(
    val id: Int = 0,
    val nombre: String = "",
    val dosis: String = "",
    val hora: String = "",
    val frecuencia: String = "",
    val notas: String? = null,
    val activo: Boolean = true
)
