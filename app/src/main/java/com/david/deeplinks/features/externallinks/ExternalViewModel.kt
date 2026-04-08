package com.david.deeplinks.features.externallinks

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class ExternalViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    // Si el link de regreso trae algo como: appdavid://payment/success?orderId=123
    val orderId: String? = savedStateHandle.get<String>("orderId")

    val message = if (orderId != null) {
        "¡Pago de la orden #$orderId completado con éxito!"
    } else {
        "¡Acción externa completada!"
    }
}