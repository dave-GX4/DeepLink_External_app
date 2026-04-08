package com.david.deeplinks.features.weblinks

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class WebLinksViewModel : ViewModel() {
    private val _uiState = MutableStateFlow("Bienvenido a la sección de Juegos de Eneba")
    val uiState = _uiState.asStateFlow()
}