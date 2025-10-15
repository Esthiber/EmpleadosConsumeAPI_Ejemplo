package edu.ucne.empleadosconsumeapi.presentation.Empleados.edit

sealed interface EditEmpleadosUiEvent {
    data class EmpleadoIdChanged(val empleadoId: String) : EditEmpleadosUiEvent
    data class NombreChanged(val nombre: String) : EditEmpleadosUiEvent
    data class EmailChanged(val email: String) : EditEmpleadosUiEvent
    data class TelefonoChanged(val telefono: String) : EditEmpleadosUiEvent
    data class SalarioChanged(val salario: String) : EditEmpleadosUiEvent
    data object PostEmpleado : EditEmpleadosUiEvent
    data object Nuevo : EditEmpleadosUiEvent
    data object LimpiarErrorMessageNombre : EditEmpleadosUiEvent
    data object LimpiarErrorMessageEmail : EditEmpleadosUiEvent
    data object LimpiarErrorMessageTelefono : EditEmpleadosUiEvent
    data object LimpiarErrorMessageSalario : EditEmpleadosUiEvent
    data class GetEmpleado(val id: Int) : EditEmpleadosUiEvent
    data object ResetSuccessMessage : EditEmpleadosUiEvent
}

