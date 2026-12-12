package org.example.p08

import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log

fun main (): Unit = runBlocking (CoroutineName("Principal")){
    val jobPare = coroutineContext[Job]
    log("Pare: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.FEINA)

    launch{
        log("Filla 1: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.FEINA)
        log("Job Filla 1 == jobPare? ${coroutineContext[Job]?.parent == jobPare}", Etiqueta.FEINA)
    }
    launch (Dispatchers.Default + CoroutineName("Segona filla")) {
        log("Filla 2: nom = ${coroutineContext[CoroutineName]?.name}", Etiqueta.FEINA)
        log("Job Filla 2 == jobPare? ${coroutineContext[Job]?.parent == jobPare}", Etiqueta.FEINA)
    }
}