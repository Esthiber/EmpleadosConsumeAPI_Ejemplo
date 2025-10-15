package edu.ucne.empleadosconsumeapi.data.remote

import edu.ucne.empleadosconsumeapi.data.remote.Dto.EmpleadoDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface EmpleadoAPI {
    @GET("api/Empleados")
    suspend fun getEmpleados(): List<EmpleadoDto>

    @GET("api/Empleados/{id}")
    suspend fun getEmpleado(@Path("id") id: Int): List<EmpleadoDto>

    // Ajustado sin {id} ya que no contamos con un id en el DTO; evita error de Retrofit.
    @PUT("api/Empleados")
    suspend fun updateEmpleado(@Body empleado: EmpleadoDto): Response<Unit>

    @POST("api/Empleados")
    suspend fun saveEmpleado(@Body empleado: EmpleadoDto): Response<Unit>

    @DELETE("api/Empleados/{id}")
    suspend fun deleteEmpleado(@Path("id") id: Int): Response<Unit>
}