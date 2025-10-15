package edu.ucne.empleadosconsumeapi.domain.validator

data class EmpleadoValidator(
    val isValid: Boolean,
    val error: String? = null
)

fun validateNombre(nombre: String): EmpleadoValidator {

    if (nombre.isNullOrBlank())
        return EmpleadoValidator(false, "El nombre no puede estar vacio")
    if (nombre.length < 3)
        return EmpleadoValidator(false, "El nombre debe tener al menos 3 caracteres")

    return EmpleadoValidator(true)
}

fun validateEmail(email: String): EmpleadoValidator {
    val emailRegex = "^[A-Za-z](.*)([@]{1})(.+)(\\.)(.+)"
    if (email.isNullOrBlank())
        return EmpleadoValidator(false, "El email no puede estar vacio")
    if (!email.matches(emailRegex.toRegex()))
        return EmpleadoValidator(false, "El email no es valido")
    return EmpleadoValidator(true)
}

fun validateTelefono(telefono: String): EmpleadoValidator {
    val telefonoRegex = "^[+]?[0-9]{10,13}\$"
    if (telefono.isNullOrBlank())
        return EmpleadoValidator(false, "El telefono no puede estar vacio")
    if (!telefono.matches(telefonoRegex.toRegex()))
        return EmpleadoValidator(false, "El telefono no es valido")
    return EmpleadoValidator(true)
}

fun validateSalario(salario: Double): EmpleadoValidator {
    if(salario <= 0.0)
        return EmpleadoValidator(false, "El salario debe ser mayor a 0")
    return EmpleadoValidator(true)
}