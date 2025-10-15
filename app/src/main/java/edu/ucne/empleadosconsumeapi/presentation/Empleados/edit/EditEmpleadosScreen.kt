package edu.ucne.empleadosconsumeapi.presentation.Empleados.edit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import edu.ucne.empleadosconsumeapi.presentation.components.EmpleadosTopAppBar
import kotlinx.coroutines.launch

@Composable
fun EditEmpleadosScreen(
    empleadoId: Int? = null,
    viewModel: EditEmpleadosViewModel = hiltViewModel(),
    goBack: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(empleadoId) {
        empleadoId?.let {
            if (it > 0) {
                viewModel.onEvent(EditEmpleadosUiEvent.GetEmpleado(it))
            }
        }
    }

    EditEmpleadosBodyScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        goBack = goBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditEmpleadosBodyScreen(
    uiState: EditEmpleadosUiState,
    onEvent: (EditEmpleadosUiEvent) -> Unit,
    goBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    // Manejar mensajes de éxito y error
    LaunchedEffect(uiState.isSuccess, uiState.errorMessage) {
        if (uiState.isSuccess && !uiState.successMessage.isNullOrBlank()) {
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = uiState.successMessage,
                    duration = SnackbarDuration.Short
                )
                onEvent(EditEmpleadosUiEvent.ResetSuccessMessage)
                goBack()
            }
        } else if (!uiState.errorMessage.isNullOrBlank()) {
            scope.launch {
                snackbarHostState.showSnackbar(
                    message = uiState.errorMessage,
                    duration = SnackbarDuration.Long
                )
            }
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = if (uiState.isSuccess)
                        MaterialTheme.colorScheme.tertiary
                    else
                        MaterialTheme.colorScheme.error
                )
            }
        },
        topBar = {
            EmpleadosTopAppBar(
                title = if (uiState.empleadoId.isNotBlank())
                    "Editar Empleado"
                else
                    "Nuevo Empleado",
                onNavigationClick = goBack
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tarjeta del formulario
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Información del Empleado",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    HorizontalDivider(color = MaterialTheme.colorScheme.outline)

                    // Campo Nombre
                    OutlinedTextField(
                        value = uiState.nombre,
                        onValueChange = {
                            onEvent(EditEmpleadosUiEvent.NombreChanged(it))
                            if (uiState.errorMessageNombre != null) {
                                onEvent(EditEmpleadosUiEvent.LimpiarErrorMessageNombre)
                            }
                        },
                        label = { Text("Nombre Completo") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = !uiState.errorMessageNombre.isNullOrBlank(),
                        supportingText = {
                            uiState.errorMessageNombre?.let { error ->
                                Text(text = error, color = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary
                        )
                    )

                    // Campo Email
                    OutlinedTextField(
                        value = uiState.email,
                        onValueChange = {
                            onEvent(EditEmpleadosUiEvent.EmailChanged(it))
                            if (uiState.errorMessageEmail != null) {
                                onEvent(EditEmpleadosUiEvent.LimpiarErrorMessageEmail)
                            }
                        },
                        label = { Text("Correo Electrónico") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        singleLine = true,
                        isError = !uiState.errorMessageEmail.isNullOrBlank(),
                        supportingText = {
                            uiState.errorMessageEmail?.let { error ->
                                Text(text = error, color = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary
                        )
                    )

                    // Campo Telefono
                    OutlinedTextField(
                        value = uiState.telefono,
                        onValueChange = {
                            onEvent(EditEmpleadosUiEvent.TelefonoChanged(it))
                            if (uiState.errorMessageTelefono != null) {
                                onEvent(EditEmpleadosUiEvent.LimpiarErrorMessageTelefono)
                            }
                        },
                        label = { Text("Teléfono") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        isError = !uiState.errorMessageTelefono.isNullOrBlank(),
                        supportingText = {
                            uiState.errorMessageTelefono?.let { error ->
                                Text(text = error, color = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary
                        )
                    )

                    // Campo Salario
                    OutlinedTextField(
                        value = uiState.salario,
                        onValueChange = {
                            onEvent(EditEmpleadosUiEvent.SalarioChanged(it))
                            if (uiState.errorMessageSalario != null) {
                                onEvent(EditEmpleadosUiEvent.LimpiarErrorMessageSalario)
                            }
                        },
                        label = { Text("Salario") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        prefix = { Text("$") },
                        isError = !uiState.errorMessageSalario.isNullOrBlank(),
                        supportingText = {
                            uiState.errorMessageSalario?.let { error ->
                                Text(text = error, color = MaterialTheme.colorScheme.error)
                            }
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            focusedLabelColor = MaterialTheme.colorScheme.primary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Botones de acción
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Botón Limpiar
                OutlinedButton(
                    onClick = { onEvent(EditEmpleadosUiEvent.Nuevo) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.secondary
                    )
                ) {
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = "Limpiar",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Limpiar")
                }

                // Botón Guardar
                Button(
                    onClick = { onEvent(EditEmpleadosUiEvent.PostEmpleado) },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    ),
                    enabled = !uiState.isLoading
                ) {
                    if (uiState.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Icon(
                            Icons.Default.Save,
                            contentDescription = "Guardar",
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (uiState.isLoading) "Guardando..." else "Guardar")
                }
            }
        }
    }
}

@Preview
@Composable
fun EditEmpleadosPreview(){
    MaterialTheme {
        EditEmpleadosBodyScreen(
            uiState = EditEmpleadosUiState(),
            onEvent = {},
            goBack = {}
        )
    }
}