package com.drt.lectorarchivos

data class Datos(
    val tamañoArchivo: Int = (25..500).random() // Tamaño aleatorio para el archivo
)




enum class Estados {
    INICIO,
    CARGANDO,
    FINALIZADO
}