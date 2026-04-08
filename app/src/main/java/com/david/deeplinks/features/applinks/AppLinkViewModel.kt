package com.david.deeplinks.features.applinks

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.david.deeplinks.core.navigation.AppLinks
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppLinkViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    val args = savedStateHandle.toRoute<AppLinks>()
    val parametroRecibido = args.id

    private val _uiState = MutableStateFlow("Has abierto un AppLink básico.\nEl ID recibido es: $parametroRecibido")
    val uiState = _uiState.asStateFlow()
}