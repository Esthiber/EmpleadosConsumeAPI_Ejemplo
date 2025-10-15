package edu.ucne.empleadosconsumeapi.data.repository

import android.util.Log
import edu.ucne.empleadosconsumeapi.data.mapper.toDomain
import edu.ucne.empleadosconsumeapi.data.mapper.toDto
import edu.ucne.empleadosconsumeapi.data.remote.RemoteDataSource
import edu.ucne.empleadosconsumeapi.data.remote.Resource
import edu.ucne.empleadosconsumeapi.domain.model.Empleado
import edu.ucne.empleadosconsumeapi.domain.repository.EmpleadoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import javax.inject.Inject

class EmpleadoRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : EmpleadoRepository {

    override fun getEmpleados(): Flow<Resource<List<Empleado>>> = flow {
        try {
            emit(Resource.Loading())
            val empleados = remoteDataSource.getEmpleados().map { it.toDomain() }
            emit(Resource.Success(empleados))
        } catch (e: HttpException) {
            emit(Resource.Error("Error de Internet ${e.message}"))
            Log.e("EmpleadoRepository", "getEmpleados: ${e.message}")
        } catch (e: Exception) {
            emit(Resource.Error("Error desconocido ${e.message}"))
            Log.e("EmpleadoRepository", "getEmpleados: ${e.message}")
        }
    }

    override fun getEmpleado(id: Int): Flow<Resource<Empleado>> = flow {
        try {
            emit(Resource.Loading())
            val empleadoDto = remoteDataSource.getEmpleado(id).firstOrNull()
            if (empleadoDto != null) {
                emit(Resource.Success(empleadoDto.toDomain()))
            } else {
                emit(Resource.Error("Empleado no encontrado"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error("Error de Internet ${e.message}"))
            Log.e("EmpleadoRepository", "getEmpleado: ${e.message}")
        } catch (e: Exception) {
            emit(Resource.Error("Error desconocido ${e.message}"))
            Log.e("EmpleadoRepository", "getEmpleado: ${e.message}")
        }
    }

    override suspend fun saveEmpleado(empleado: Empleado) =
        remoteDataSource.saveEmpleado(empleado.toDto())

    override suspend fun updateEmpleado(empleado: Empleado) =
        remoteDataSource.updateEmpleado(empleado.toDto())

    override suspend fun deleteEmpleado(id: Int) =
        remoteDataSource.deleteEmpleado(id)
}
