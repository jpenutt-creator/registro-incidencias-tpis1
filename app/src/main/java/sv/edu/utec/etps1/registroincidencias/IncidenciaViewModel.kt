package sv.edu.utec.etps1.registroincidencias

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class IncidenciaViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase
        .obtenerBase(application)
        .incidenciaDao()

    val incidencias = dao.listar()

    var titulo by mutableStateOf("")
        private set

    var prioridad by mutableStateOf("Sin prioridad")
        private set

    var errorTitulo by mutableStateOf("")
        private set

    fun actualizarTitulo(valor: String) {
        titulo = valor

        if (valor.isNotBlank()) {
            errorTitulo = ""
        }
    }

    fun seleccionarPrioridad() {
        prioridad = "Alta"
    }

    fun guardarIncidencia(descripcion: String) {

        if (titulo.isBlank()) {
            errorTitulo = "El título es obligatorio"
            return
        }

        errorTitulo = ""

        viewModelScope.launch {
            dao.insertar(
                Incidencia(
                    titulo = titulo,
                    descripcion = descripcion,
                    prioridad = prioridad
                )
            )
        }
    }
}