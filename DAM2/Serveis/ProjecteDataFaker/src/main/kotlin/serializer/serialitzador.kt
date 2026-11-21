package org.example.serializer

import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import java.io.File

class GeneradorJson() {
    companion object {
        //inline fun ens permet trovar el tipus de KSerializer a buscar...º
        inline fun <reified T> generarLlista(llista: List<T>, ruta: String): String {
            val text = Json.encodeToString(llista)
            val jsonBonic = Json { prettyPrint = true }
            val resultat = jsonBonic.encodeToString(JsonElement.serializer(), Json.parseToJsonElement(text))

            File(ruta).writeText(resultat)
            return resultat
        }

        inline fun <reified T> generarClasse(element: T, ruta: String): String {
            val text = Json.encodeToString(element)
            val jsonBonic = Json { prettyPrint = true }
            val resultat = jsonBonic.encodeToString(JsonElement.serializer(), Json.parseToJsonElement(text))

            File(ruta).writeText(resultat)
            return resultat
        }
    }
}