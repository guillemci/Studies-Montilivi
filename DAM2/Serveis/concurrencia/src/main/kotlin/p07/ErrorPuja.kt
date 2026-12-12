package org.example.p07

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

private fun main(): Unit = runBlocking {
    try {
        carregaPantalla()
    }
    catch (e: IllegalStateException) {
        log("main ha rebut l'error: ${e.message}", Etiqueta.PRINCIPAL)
    }
}

private suspend fun carregaPantalla() {
    coroutineScope {
        launch {
            delay(300)
            log("A: Falla!", Etiqueta.ERROR)
            throw IllegalStateException("")
        }
        launch {
            try {
                delay(1000)
                log("B: Falla!", Etiqueta.ERROR)
                throw IllegalStateException("")
            }
            finally {
                log("B: Falla!", Etiqueta.ERROR)
            }
        }
    }

}