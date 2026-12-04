package com.evagallardo.repasopmdm.cuaderno.practica5

import kotlinx.serialization.Serializable

@Serializable
data class Libro(
    val titulo: String,
    val autor: String,
    val anio: Int,
    val resumen: String
)

val librosDeEjemplo = listOf(
    Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Las aventuras de un hidalgo que se cree caballero andante."),
    Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "La saga de la familia Buendía en Macondo."),
    Libro("La casa de los espíritus", "Isabel Allende", 1982, "Varias generaciones de la familia Trueba."),
    Libro("El nombre del viento", "Patrick Rothfuss", 2007, "Kvothe narra su propia historia.")
)
