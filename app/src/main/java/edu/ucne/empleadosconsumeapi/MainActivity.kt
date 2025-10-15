package edu.ucne.empleadosconsumeapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import dagger.hilt.android.AndroidEntryPoint
import edu.ucne.empleadosconsumeapi.presentation.Empleados.edit.EditEmpleadosScreen
import edu.ucne.empleadosconsumeapi.presentation.Empleados.list.ListEmpleadosScreen
import edu.ucne.empleadosconsumeapi.ui.theme.EmpleadosConsumeAPITheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EmpleadosConsumeAPITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EmpleadosNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun EmpleadosNavigation(
    modifier: Modifier = Modifier
) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.List) }

    when (currentScreen) {
        is Screen.List -> {
            ListEmpleadosScreen(
                createEmpleado = {
                    currentScreen = Screen.Edit()
                },
                goToEmpleado = { empleadoId ->
                    currentScreen = Screen.Edit(empleadoId)
                },
                goBack = {
                    // En la pantalla principal, no hay navegación hacia atrás
                    // Opcional: finish() para cerrar la app
                }
            )
        }
        is Screen.Edit -> {
            EditEmpleadosScreen(
                empleadoId = (currentScreen as Screen.Edit).empleadoId,
                goBack = {
                    currentScreen = Screen.List
                }
            )
        }
    }
}

sealed class Screen {
    data object List : Screen()
    data class Edit(val empleadoId: Int? = null) : Screen()
}
