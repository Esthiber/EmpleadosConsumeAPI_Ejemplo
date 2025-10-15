package edu.ucne.empleadosconsumeapi.presentation.Empleados.edit

data class EditEmpleadosUiState(
    val empleadoId: String = "",
    val nombre: String = "",
    val email: String = "",
    val telefono: String = "",
    val salario: String = "",
    val errorMessage: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessageNombre: String? = null,
    val errorMessageEmail: String? = null,
    val errorMessageTelefono: String? = null,
    val errorMessageSalario: String? = null,
    val successMessage: String? = null
)

