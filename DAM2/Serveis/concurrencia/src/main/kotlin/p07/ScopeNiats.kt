package org.example.p07

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

fun main() {
    runBlocking {
        log("runBlocking obre un ambit: A", Etiqueta.PRINCIPAL)
        launch {
            delay(10000)
            log("Filla de Runblocking a acabat", Etiqueta.FEINA)
        }

        coroutineScope {
            log("Obre un altre àmbit: B", Etiqueta.PRINCIPAL)
            launch {
                delay(5000)
                log("Filla de B: a acabat", Etiqueta.FEINA)
            }
            log("S'ha llençat la segona corrutina filla")
        }
        log("B ha acabat la segona corrutina filla")
        launch {
            delay(200)
            log("Filla de PENE a acabat", Etiqueta.FEINA)
        }
    }
    log("RunBlocking ha acabat ")
}