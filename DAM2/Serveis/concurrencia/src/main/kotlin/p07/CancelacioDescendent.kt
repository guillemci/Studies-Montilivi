package org.example.p07

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

fun main(): Unit = runBlocking {
    val pare = launch {
        launch {
            try {
                delay(1000)
                log("Filla 1:Acabada", Etiqueta.FEINA)
            }finally {
                log("Filla 1:Cancellada", Etiqueta.CANCELLACIO)
            }
        }
        launch {
            try {
                delay(1000)
                log("Filla 2:Acabada", Etiqueta.FEINA)
            }finally {
                log("Filla 2:Cancellada", Etiqueta.CANCELLACIO)
            }
        }
    }
    delay(300)
    pare.cancel()
    pare.join()
    log("Programa finalitza", Etiqueta.PRINCIPAL)
}