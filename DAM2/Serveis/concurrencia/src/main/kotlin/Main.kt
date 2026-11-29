package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

fun main(): Unit = runBlocking {
    log("Inici", Etiqueta.PRINCIPAL)

    launch {
        delay(500)
        log("Sóc la corrutina filla", Etiqueta.FEINA)
    }

    log("He llançat la filla", Etiqueta.PRINCIPAL)
}