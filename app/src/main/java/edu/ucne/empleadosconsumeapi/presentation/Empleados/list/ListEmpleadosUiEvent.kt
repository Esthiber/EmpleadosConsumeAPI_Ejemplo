package edu.ucne.empleadosconsumeapi.presentation.Empleados.list

sealed interface ListEmpleadosUiEvent {
    data object GetEmpleados : ListEmpleadosUiEvent
}

