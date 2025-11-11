package mx.edu.utng.mrs.meditationtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utng.mrs.meditationtracker.data.database.MeditationDatabase
import mx.edu.utng.mrs.meditationtracker.data.repository.MeditationRepository
import mx.edu.utng.mrs.meditationtracker.navigation.NavigationGraph
import mx.edu.utng.mrs.meditationtracker.ui.theme.MeditationTrackerTheme
import mx.edu.utng.mrs.meditationtracker.ui.viewmodel.MeditationViewModel
import mx.edu.utng.mrs.meditationtracker.ui.viewmodel.MeditationViewModelFactory
import mx.edu.utng.mrs.meditationtracker.util.TestDataHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        // 1️⃣ Inicializar la base de datos y el repositorio
        val database = MeditationDatabase.getDatabase(applicationContext)
        val repository = MeditationRepository(database.meditationDao())

        // 2️⃣ AGREGAR ESTA LÍNEA — SOLO PARA DESARROLLO
        // Carga datos de ejemplo en la base de datos (útil para probar la UI)
        TestDataHelper.insertSampleData(repository)

        // 3️⃣ Interfaz con Jetpack Compose
        setContent {
            MeditationTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: MeditationViewModel = viewModel(
                        factory = MeditationViewModelFactory(repository)
                    )
                    NavigationGraph(viewModel = viewModel)
                }
            }
        }
    }
}
