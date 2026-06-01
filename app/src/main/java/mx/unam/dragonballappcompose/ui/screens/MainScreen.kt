package mx.unam.dragonballappcompose.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.unam.dragonballappcompose.ui.components.CharacterCard
import mx.unam.dragonballappcompose.viewmodel.MainViewModel

@Composable
fun MainScreen(
    viewModel: MainViewModel = viewModel()
) {
    // collectAsStateWithLifecycle convierte el StateFlow en State de Compose.
    // Cada vez que uiState cambia, Compose redibuja solo lo que cambió.
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Estado local del texto del buscador — solo le importa a este composable
    var searchText by remember { mutableStateOf("") }
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(top = 24.dp)
    ) {
        // --- Título ---
        Text(
            text     = "Dragon Ball",
            style    = MaterialTheme.typography.headlineMedium,
            color    = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            text     = "Busca tus personajes favoritos",
            style    = MaterialTheme.typography.bodyMedium,
            color    = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Barra de búsqueda ---
        Row(
            modifier          = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value         = searchText,
                onValueChange = { searchText = it },
                placeholder   = { Text("Nombre del personaje…") },
                singleLine    = true,
                modifier      = Modifier.weight(1f),
                shape         = MaterialTheme.shapes.medium,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        keyboardController?.hide()
                        viewModel.searchCharacters(searchText)
                    }
                ),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor   = MaterialTheme.colorScheme.primary,
                    focusedLabelColor    = MaterialTheme.colorScheme.primary,
                    cursorColor          = MaterialTheme.colorScheme.primary
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    keyboardController?.hide()
                    viewModel.searchCharacters(searchText)
                },
                shape  = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Buscar")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // --- Contenido dinámico según el estado ---
        when {

            // 1. Cargando
            uiState.isLoading -> {
                Box(
                    modifier        = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // 2. Error o sin resultados
            uiState.errorMessage != null -> {
                Box(
                    modifier        = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text      = uiState.errorMessage!!,
                        style     = MaterialTheme.typography.bodyMedium,
                        color     = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                        textAlign = TextAlign.Center,
                        modifier  = Modifier.padding(horizontal = 32.dp)
                    )
                }
            }

            // 3. Pantalla inicial (todavía no buscó nada)
            !uiState.hasSearched -> {
                Box(
                    modifier        = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text      = "Busca tu personaje favorito\nde Dragon Ball",
                        style     = MaterialTheme.typography.bodyMedium,
                        color     = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            // 4. Lista de resultados
            else -> {
                // LazyColumn reemplaza al RecyclerView completo.
                // No necesita Adapter ni ViewHolder — solo describes cómo
                // se ve UN item y Compose se encarga del resto.
                LazyColumn {
                    items(
                        items = uiState.characters,
                        key   = { it.id }   // key mejora el rendimiento al animar cambios
                    ) { character ->
                        CharacterCard(character = character)
                    }
                }
            }
        }
    }
}