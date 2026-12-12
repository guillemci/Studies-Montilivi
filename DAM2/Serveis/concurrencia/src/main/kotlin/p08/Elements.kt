package org.example.p08

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.example.comu.Etiqueta
import org.example.comu.log
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext

fun main() = runBlocking {
    val gestor = CoroutineExceptionHandler { context, throwable ->
        log("Error no capturat: ${throwable.message}", Etiqueta.ERROR)
    }

    val context: CoroutineContext = Dispatchers.Default + CoroutineName("Descarrega opcions") + gestor
    val context2: CoroutineContext = Dispatchers.Default + CoroutineName("Segon context")  + gestor + Dispatchers.Main

    log("Nom: ${context[CoroutineName]?.name}", Etiqueta.RESULTAT)
    log("Nom: ${context2[ContinuationInterceptor]}", Etiqueta.RESULTAT)
    log("Job: ${context[Job]}", Etiqueta.RESULTAT)

    launch(context) {
        log("Dins del launch -> " +
        "Nom: ${context2[CoroutineName]?.name}" +
        "Job: ${context[Job]}", Etiqueta.FEINA
        )
    }.join()
}