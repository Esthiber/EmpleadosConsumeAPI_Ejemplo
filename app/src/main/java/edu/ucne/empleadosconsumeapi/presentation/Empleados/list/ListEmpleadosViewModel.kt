package edu.ucne.empleadosconsumeapi.presentation.Empleados.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.empleadosconsumeapi.data.remote.Resource
import edu.ucne.empleadosconsumeapi.domain.usecases.GetEmpleadosUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListEmpleadosViewModel @Inject constructor(
    private val getEmpleadosUseCase: GetEmpleadosUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ListEmpleadosUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getEmpleados()
    }

    fun onEvent(event: ListEmpleadosUiEvent) {
        when (event) {
            ListEmpleadosUiEvent.GetEmpleados -> getEmpleados()
        }
    }

    private fun getEmpleados() {
        viewModelScope.launch {
            getEmpleadosUseCase().collectLatest { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiState.update { it.copy(isLoading = true) }
                    }
                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                empleados = result.data ?: emptyList(),
                                isLoading = false,
                                errorMessage = null
                            )
                        }
                    }
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                errorMessage = result.message ?: "Error desconocido",
                                isLoading = false
                            )
                        }
                    }
                }
            }
        }
    }
}
