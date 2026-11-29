package org.example.p02

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log
import kotlin.time.Duration.Companion.milliseconds

private suspend fun descarregaFitxer(url : String) : String {
    log("inicia la descarrefa de $url", Etiqueta.FEINA)
    delay(1000.milliseconds)
    log("final de la descarrega de $url", Etiqueta.FEINA)
    return "contingut de $url"
}

private suspend fun descarregaDosFitxers() : List<String> {
    val primer = descarregaFitxer("google.com")
    val segon = descarregaFitxer("kotlinlang.org")

    return listOf(primer, segon)
}

fun main() {
    log("Inici del programa", Etiqueta.PRINCIPAL)

    runBlocking {
        log("DIns de run Blocking", Etiqueta.PRINCIPAL)
        descarregaDosFitxers()
    }
    log ("he sortit de runblocki ng", Etiqueta.PRINCIPAL)
}