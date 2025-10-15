package edu.ucne.empleadosconsumeapi.domain.model

data class Empleado(
    val empleadoId: Int,
    val nombre: String,
    val email: String,
    val telefono: String,
    val salario: Double
)
