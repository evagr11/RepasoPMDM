package com.evagallardo.repasopmdm.cuaderno.practica3

import kotlinx.serialization.Serializable

/** data class: nombre, horas y profesor (+ descripción breve: actividad adicional). */
@Serializable
data class Asignatura(
    val nombre: String,
    val horas: Int,
    val profesor: String,
    val descripcion: String
)
