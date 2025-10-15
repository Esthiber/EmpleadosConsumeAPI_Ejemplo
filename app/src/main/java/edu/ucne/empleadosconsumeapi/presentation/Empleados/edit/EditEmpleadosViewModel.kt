package edu.ucne.empleadosconsumeapi.presentation.Empleados.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.empleadosconsumeapi.data.remote.Resource
import edu.ucne.empleadosconsumeapi.domain.model.Empleado
import edu.ucne.empleadosconsumeapi.domain.usecases.GetEmpleadoUseCase
import edu.ucne.empleadosconsumeapi.domain.usecases.SaveEmpleadoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditEmpleadosViewModel @Inject constructor(
    private val getEmpleadoUseCase: GetEmpleadoUseCase,
    private val saveEmpleadoUseCase: SaveEmpleadoUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(EditEmpleadosUiState())
    val uiState = _uiState.asStateFlow()

    fun onEvent(event: EditEmpleadosUiEvent) {
        when (event) {
            is EditEmpleadosUiEvent.EmpleadoIdChanged -> empleadoIdChanged(event.empleadoId)
            is EditEmpleadosUiEvent.NombreChanged -> nombreChanged(event.nombre)
            is EditEmpleadosUiEvent.EmailChanged -> emailChanged(event.email)
            is EditEmpleadosUiEvent.TelefonoChanged -> telefonoChanged(event.telefono)
            is EditEmpleadosUiEvent.SalarioChanged -> salarioChanged(event.salario)
            EditEmpleadosUiEvent.PostEmpleado -> addEmpleado()
            EditEmpleadosUiEvent.Nuevo -> nuevo()
            EditEmpleadosUiEvent.LimpiarErrorMessageNombre -> limpiarErrorMessageNombre()
            EditEmpleadosUiEvent.LimpiarErrorMessageEmail -> limpiarErrorMessageEmail()
            EditEmpleadosUiEvent.LimpiarErrorMessageTelefono -> limpiarErrorMessageTelefono()
            EditEmpleadosUiEvent.LimpiarErrorMessageSalario -> limpiarErrorMessageSalario()
            is EditEmpleadosUiEvent.GetEmpleado -> findEmpleado(event.id)
            EditEmpleadosUiEvent.ResetSuccessMessage -> _uiState.update { it.copy(isSuccess = false, successMessage = null) }
        }
    }

    private fun empleadoIdChanged(empleadoId: String) {
        _uiState.update { it.copy(empleadoId = empleadoId) }
    }

    private fun nombreChanged(nombre: String) {
        _uiState.update { it.copy(nombre = nombre) }
    }

    private fun emailChanged(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    private fun telefonoChanged(telefono: String) {
        _uiState.update { it.copy(telefono = telefono) }
    }

    private fun salarioChanged(salario: String) {
        _uiState.update { it.copy(salario = salario) }
    }

    private fun limpiarErrorMessageNombre() {
        _uiState.update { it.copy(errorMessageNombre = null) }
    }

    private fun limpiarErrorMessageEmail() {
        _uiState.update { it.copy(errorMessageEmail = null) }
    }

    private fun limpiarErrorMessageTelefono() {
        _uiState.update { it.copy(errorMessageTelefono = null) }
    }

    private fun limpiarErrorMessageSalario() {
        _uiState.update { it.copy(errorMessageSalario = null) }
    }

    private fun nuevo() {
        _uiState.update {
            it.copy(
                empleadoId = "",
                nombre = "",
                email = "",
                telefono = "",
                salario = "",
                errorMessage = null,
                errorMessageNombre = null,
                errorMessageEmail = null,
                errorMessageTelefono = null,
                errorMessageSalario = null
            )
        }
    }

    private fun addEmpleado() {
        viewModelScope.launch {
            // Limpiar errores previos
            _uiState.update {
                it.copy(
                    errorMessageNombre = null,
                    errorMessageEmail = null,
                    errorMessageTelefono = null,
                    errorMessageSalario = null,
                    errorMessage = null,
                    isLoading = true
                )
            }

            val nombre = _uiState.value.nombre.trim()
            val email = _uiState.value.email.trim()
            val telefono = _uiState.value.telefono.trim()
            val salarioStr = _uiState.value.salario.trim()
            val salario = salarioStr.replace(',', '.').toDoubleOrNull() ?: 0.0

            val empleado = Empleado(
                empleadoId = 0,
                nombre = nombre,
                email = email,
                telefono = telefono,
                salario = salario
            )

            // El UseCase ya maneja las validaciones
            val result = saveEmpleadoUseCase(empleado)

            result.fold(
                onSuccess = {
                    _uiState.update {
                        it.copy(
                            isSuccess = true,
                            successMessage = "Empleado guardado correctamente",
                            errorMessage = null,
                            isLoading = false
                        )
                    }
                    nuevo()
                },
                onFailure = { exception ->
                    // Mapear errores de validación a los campos correspondientes
                    val errorMsg = exception.message ?: "Error desconocido"
                    when {
                        errorMsg.contains("nombre", ignoreCase = true) -> {
                            _uiState.update { it.copy(errorMessageNombre = errorMsg, isLoading = false) }
                        }
                        errorMsg.contains("email", ignoreCase = true) || errorMsg.contains("correo", ignoreCase = true) -> {
                            _uiState.update { it.copy(errorMessageEmail = errorMsg, isLoading = false) }
                        }
                        errorMsg.contains("teléfono", ignoreCase = true) || errorMsg.contains("telefono", ignoreCase = true) -> {
                            _uiState.update { it.copy(errorMessageTelefono = errorMsg, isLoading = false) }
                        }
                        errorMsg.contains("salario", ignoreCase = true) -> {
                            _uiState.update { it.copy(errorMessageSalario = errorMsg, isLoading = false) }
                        }
                        else -> {
                            _uiState.update {
                                it.copy(
                                    errorMessage = errorMsg,
                                    isLoading = false
                                )
                            }
                        }
                    }
                }
            )
        }
    }

    private fun findEmpleado(id: Int) {
        viewModelScope.launch {
            if (id > 0) {
                getEmpleadoUseCase(id).collect { resource ->
                    when (resource) {
                        is Resource.Success -> {
                            val empleado = resource.data
                            _uiState.update {
                                it.copy(
                                    empleadoId = empleado?.empleadoId?.toString() ?: "",
                                    nombre = empleado?.nombre ?: "",
                                    email = empleado?.email ?: "",
                                    telefono = empleado?.telefono ?: "",
                                    salario = empleado?.salario?.toString() ?: "",
                                    isLoading = false
                                )
                            }
                        }
                        is Resource.Error -> {
                            _uiState.update { it.copy(errorMessage = resource.message, isLoading = false) }
                        }
                        is Resource.Loading -> {
                            _uiState.update { it.copy(isLoading = true) }
                        }
                    }
                }
            }
        }
    }
}
