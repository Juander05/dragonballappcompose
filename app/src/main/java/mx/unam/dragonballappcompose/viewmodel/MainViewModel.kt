package mx.unam.dragonballappcompose.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import mx.unam.dragonballappcompose.data.models.Character
import mx.unam.dragonballappcompose.data.repository.CharacterRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// Todo el estado de la pantalla en un solo objeto
data class CharacterUiState(
    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val hasSearched: Boolean = false
)

class MainViewModel : ViewModel() {

    private val repository = CharacterRepository()

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    fun searchCharacters(name: String) {
        if (name.isBlank()) {
            _uiState.update { it.copy(errorMessage = "Escribe el nombre de un personaje") }
            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMessage = null, hasSearched = true)
            }

            val result = repository.searchCharacters(name.trim())

            result.fold(
                onSuccess = { characters ->
                    _uiState.update {
                        it.copy(
                            characters = characters,
                            isLoading = false,
                            errorMessage = if (characters.isEmpty())
                                "No se encontraron personajes con ese nombre"
                            else null
                        )
                    }
                },
                onFailure = { exception ->
                    _uiState.update {
                        it.copy(
                            characters = emptyList(),
                            isLoading = false,
                            errorMessage = when {
                                exception.message?.contains("Unable to resolve host") == true ->
                                    "Sin conexión a Internet"
                                exception.message?.contains("timeout") == true ->
                                    "La conexión tardó demasiado "
                                else ->
                                    "Ocurrió un error inesperado"
                            }
                        )
                    }
                }
            )
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}