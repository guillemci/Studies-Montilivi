package org.example.p07

import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

fun main() {
    runBlocking {
        GlobalScope.launch {
            log("GlobalScope: Començo", Etiqueta.FEINA)
            delay(1000)
            log("GlobalScope: Acabo", Etiqueta.FEINA)
        }
        delay(100)
        log("Runblockintg acaba", Etiqueta.PRINCIPAL)
    }

    Thread.sleep(2000)
    log("Programa acabat", Etiqueta.PRINCIPAL)
}