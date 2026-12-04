package com.evagallardo.repasopmdm.core

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

/*
 * RUTAS (claves de navegación) – Navigation 3
 * - Cada pantalla es una clave que implementa NavKey y es @Serializable
 *   (serializar = convertir a texto para poder guardarla y compartirla).
 * - data object  → pantalla SIN parámetros.
 * - data class   → pantalla CON parámetros (ej. IMCResult recibe el resultado).
 */
@Serializable data object Menu : NavKey

@Serializable data object Chuleta : NavKey
@Serializable data object M1Componentes : NavKey
@Serializable data object M2Organizacion : NavKey
@Serializable data object M3Modifier : NavKey
@Serializable data object M4Estado : NavKey
@Serializable data object M5Scaffold : NavKey
@Serializable data object M6Navegacion : NavKey

@Serializable data object IMC : NavKey
@Serializable data class IMCResult(val result: Float) : NavKey

@Serializable data object ExamenA : NavKey
@Serializable data object ExamenB : NavKey
@Serializable data object Guia1 : NavKey
@Serializable data object Guia2 : NavKey

@Serializable data object Cuaderno : NavKey
@Serializable data class Practica(val numero: Int) : NavKey

@Serializable data object CodelabPropina : NavKey
@Serializable data object NavHostDemo : NavKey

@Serializable data object ExamenInscripcion : NavKey

// UT4 · SettingsApp (módulo 8)
@Serializable data object M8DataStore : NavKey
@Serializable data object SettingsApp : NavKey
