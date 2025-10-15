package edu.ucne.empleadosconsumeapi.domain.usecases

import edu.ucne.empleadosconsumeapi.data.remote.Resource
import edu.ucne.empleadosconsumeapi.domain.model.Empleado
import edu.ucne.empleadosconsumeapi.domain.repository.EmpleadoRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetEmpleadoUseCase @Inject constructor(
    private val repository: EmpleadoRepository
) {
    operator fun invoke(id: Int): Flow<Resource<Empleado>> {
        return repository.getEmpleado(id)
    }
}
