package com.drt.lectorarchivos

import android.R.attr.text
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun IU (vm: MyViewModel) {

    val estado by vm._estadoFLow.collectAsState()
    val progreso by vm._progresoFlow.collectAsState()
    val mensaje by vm._resultadoFLow.collectAsState()

    Column(
        modifier= Modifier.fillMaxWidth().fillMaxHeight().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround)
    {
        Text (
            text = "Estado: $estado"
        )
        Text (
            text = "Tamaño del archivo: ${vm.datos.tamañoArchivo} KB"
        )

        Column() {
            Text(
                text = "Progreso : $progreso %"
            )
        }

        Button(
            onClick = {vm.simularLectura() },
            enabled = estado != Estados.CARGANDO
        ) {
            Text(text = "Iniciar")
        }





    }




}

