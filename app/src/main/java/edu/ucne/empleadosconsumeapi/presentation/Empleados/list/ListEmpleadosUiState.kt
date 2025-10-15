package edu.ucne.empleadosconsumeapi.presentation.Empleados.list

import edu.ucne.empleadosconsumeapi.domain.model.Empleado

data class ListEmpleadosUiState(
    val empleados: List<Empleado> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
