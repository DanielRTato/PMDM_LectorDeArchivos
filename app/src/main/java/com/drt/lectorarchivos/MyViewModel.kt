package com.drt.lectorarchivos

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch


class MyViewModel() : ViewModel() {

    private val TAG_LOG = "miDebug"

    var datos = Datos()
    val _estadoFLow = MutableStateFlow(Estados.INICIO)
    val _progresoFlow = MutableStateFlow(0)
    val _resultadoFLow = MutableStateFlow("")

    init {
        Log.d(
            TAG_LOG,
            "Inicializando el ViewModel - Estado: ${Estados.INICIO}, tamaño del archivo: ${datos.tamañoArchivo} KB"
        )
    }


    fun simularLectura() {
        viewModelScope.launch {

            // Reset de valores por si se reinicia la lectura
            _progresoFlow.value = 0
            _resultadoFLow.value = ""

            _estadoFLow.value = Estados.CARGANDO
            _resultadoFLow.value = "Estado actual: ${Estados.CARGANDO}"
            Log.d(TAG_LOG, "Cargando el archivo. Estado actual - ${Estados.CARGANDO}")

            val retraso =
                10L * datos.tamañoArchivo // Para simular que a mayor tamaño más tarda en leer

            for (i in 0..100 step 10) {
                _progresoFlow.value = i
                delay(retraso)
            }
            _estadoFLow.value = Estados.FINALIZADO
            _resultadoFLow.value = "Estado actual: ${Estados.FINALIZADO}."

            nuevoArchivo()

        }

    }

    private fun nuevoArchivo() {
        datos = Datos()
        _estadoFLow.value = Estados.INICIO
        _progresoFlow.value = 0
        Log.d(TAG_LOG, "Nuevo archivo generado. Tamaño: ${datos.tamañoArchivo} KB")

    }


}