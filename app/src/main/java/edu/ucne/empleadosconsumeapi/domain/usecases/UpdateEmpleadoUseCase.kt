package edu.ucne.empleadosconsumeapi.domain.usecases

import edu.ucne.empleadosconsumeapi.domain.model.Empleado
import edu.ucne.empleadosconsumeapi.domain.repository.EmpleadoRepository
import edu.ucne.empleadosconsumeapi.domain.validator.validateEmail
import edu.ucne.empleadosconsumeapi.domain.validator.validateNombre
import edu.ucne.empleadosconsumeapi.domain.validator.validateSalario
import edu.ucne.empleadosconsumeapi.domain.validator.validateTelefono
import javax.inject.Inject

class UpdateEmpleadoUseCase @Inject constructor(
    private val repository: EmpleadoRepository
) {
    suspend operator fun invoke(empleado: Empleado): Result<Unit> {
        // Validar nombre
        val nombreValidation = validateNombre(empleado.nombre)
        if (!nombreValidation.isValid) {
            return Result.failure(Exception(nombreValidation.error))
        }

        // Validar email
        val emailValidation = validateEmail(empleado.email)
        if (!emailValidation.isValid) {
            return Result.failure(Exception(emailValidation.error))
        }

        // Validar telefono
        val telefonoValidation = validateTelefono(empleado.telefono)
        if (!telefonoValidation.isValid) {
            return Result.failure(Exception(telefonoValidation.error))
        }

        // Validar salario
        val salarioValidation = validateSalario(empleado.salario)
        if (!salarioValidation.isValid) {
            return Result.failure(Exception(salarioValidation.error))
        }

        return try {
            repository.updateEmpleado(empleado)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
