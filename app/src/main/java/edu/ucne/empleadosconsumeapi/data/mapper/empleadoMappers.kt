package edu.ucne.empleadosconsumeapi.data.mapper

import edu.ucne.empleadosconsumeapi.data.remote.Dto.EmpleadoDto
import edu.ucne.empleadosconsumeapi.domain.model.Empleado

fun EmpleadoDto.toDomain() = Empleado(
    empleadoId = this.empleadoId ?: 0,
    nombre = this.nombre ?: "",
    email = this.email ?: "",
    telefono = this.telefono ?: "",
    salario = this.salario ?: 0.0
)

fun Empleado.toDto() = EmpleadoDto(
    empleadoId = this.empleadoId,
    nombre = this.nombre,
    email = this.email,
    telefono = this.telefono,
    salario = this.salario
)