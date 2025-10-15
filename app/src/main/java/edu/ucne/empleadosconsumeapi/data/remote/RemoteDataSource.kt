package edu.ucne.empleadosconsumeapi.data.remote

import android.util.Log
import edu.ucne.empleadosconsumeapi.data.remote.Dto.EmpleadoDto
import javax.inject.Inject

class RemoteDataSource @Inject constructor(
    private val api: EmpleadoAPI
) {
    suspend fun getEmpleados(): List<EmpleadoDto> {
        Log.d("RemoteDataSource", "Llamando a getEmpleados()")
        try {
            val response = api.getEmpleados()
            Log.d("RemoteDataSource", "getEmpleados - Respuesta exitosa: ${response.size} empleados")
            response.forEachIndexed { index, empleado ->
                Log.d("RemoteDataSource", "Empleado[$index]: Nombre=${empleado.nombre}, Email=${empleado.email}, Telefono=${empleado.telefono}, Salario=${empleado.salario}")
            }
            return response
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Error en getEmpleados(): ${e.message}", e)
            throw e
        }
    }

    suspend fun getEmpleado(id: Int): List<EmpleadoDto> {
        Log.d("RemoteDataSource", "Llamando a getEmpleado(id=$id)")
        try {
            val response = api.getEmpleado(id)
            Log.d("RemoteDataSource", "getEmpleado - Respuesta exitosa: ${response.size} empleados para id=$id")
            response.forEachIndexed { index, empleado ->
                Log.d("RemoteDataSource", "Empleado[$index]: Nombre=${empleado.nombre}, Email=${empleado.email}, Telefono=${empleado.telefono}, Salario=${empleado.salario}")
            }
            return response
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Error en getEmpleado(id=$id): ${e.message}", e)
            throw e
        }
    }

    suspend fun updateEmpleado(empleado: EmpleadoDto) {
        Log.d("RemoteDataSource", "Llamando a updateEmpleado: ${empleado}")
        try {
            val response = api.updateEmpleado(empleado)
            Log.d("RemoteDataSource", "updateEmpleado - Respuesta: ${response.code()}")
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Error en updateEmpleado(): ${e.message}", e)
            throw e
        }
    }

    suspend fun saveEmpleado(empleado: EmpleadoDto) {
        Log.d("RemoteDataSource", "Llamando a saveEmpleado: ${empleado}")
        try {
            val response = api.saveEmpleado(empleado)
            Log.d("RemoteDataSource", "saveEmpleado - Respuesta: ${response.code()}")
            if (response.isSuccessful) {
                Log.d("RemoteDataSource", "Empleado guardado exitosamente")
            } else {
                Log.e("RemoteDataSource", "Error al guardar empleado - Código: ${response.code()}, Mensaje: ${response.message()}")
            }
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Error en saveEmpleado(): ${e.message}", e)
            throw e
        }
    }

    suspend fun deleteEmpleado(id: Int) {
        Log.d("RemoteDataSource", "Llamando a deleteEmpleado(id=$id)")
        try {
            val response = api.deleteEmpleado(id)
            Log.d("RemoteDataSource", "deleteEmpleado - Respuesta: ${response.code()}")
        } catch (e: Exception) {
            Log.e("RemoteDataSource", "Error en deleteEmpleado(id=$id): ${e.message}", e)
            throw e
        }
    }
}