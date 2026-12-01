package org.example.Main

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.example.Debug.Registre
import org.example.Debug.Registre.log

fun main() = runBlocking {
    log("Obrim la cuina", Registre.Etiqueta.RESUM)
    delay(timeMillis = 1000)
    log("Ha passat un segon", Registre.Etiqueta.RESUM)
    log("Línia sense etiqueta")
}
