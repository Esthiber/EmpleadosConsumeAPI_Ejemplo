package edu.ucne.empleadosconsumeapi.domain.usecases

import edu.ucne.empleadosconsumeapi.domain.repository.EmpleadoRepository
import javax.inject.Inject

class DeleteEmpleadoUseCase @Inject constructor(
    private val repository: EmpleadoRepository
) {
    suspend operator fun invoke(id: Int) {
        repository.deleteEmpleado(id)
    }
}
