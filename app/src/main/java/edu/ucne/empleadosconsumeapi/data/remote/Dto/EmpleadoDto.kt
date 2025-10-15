package edu.ucne.empleadosconsumeapi.data.remote.Dto

import com.squareup.moshi.Json

data class EmpleadoDto(
    @Json(name = "empleadoId")
    val empleadoId: Int? = 0,

    @Json(name = "nombre")
    val nombre: String? = "",

    @Json(name = "email")
    val email: String? = "",

    @Json(name = "telefono")
    val telefono: String? = "",

    @Json(name = "salario")
    val salario: Double? = 0.0
)
