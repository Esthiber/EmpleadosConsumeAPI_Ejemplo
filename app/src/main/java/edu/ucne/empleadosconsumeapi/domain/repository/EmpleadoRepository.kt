package edu.ucne.empleadosconsumeapi.domain.repository

import edu.ucne.empleadosconsumeapi.data.remote.Resource
import edu.ucne.empleadosconsumeapi.domain.model.Empleado
import kotlinx.coroutines.flow.Flow

interface EmpleadoRepository {
    fun getEmpleados(): Flow<Resource<List<Empleado>>>
    fun getEmpleado(id: Int): Flow<Resource<Empleado>>
    suspend fun saveEmpleado(empleado: Empleado)
    suspend fun updateEmpleado(empleado: Empleado)
    suspend fun deleteEmpleado(id: Int)
}