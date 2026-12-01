package org.example.Main

import kotlinx.coroutines.runBlocking
import org.example.Debug.Registre
import org.example.Debug.Registre.log
import org.example.Model.Ingredient
import org.example.Model.Plat
import org.example.Model.TipusRecurs

fun main(): Unit = runBlocking {
    val macarrons = Plat(
        nom = "Macarrons gratinats",
        ingredients = listOf(
            Ingredient("Pasta", 1000, TipusRecurs.FOGONS),
            Ingredient("Sofregit", 1000, TipusRecurs.FOGONS),
            Ingredient("Gratinat", 2000, TipusRecurs.FORN),
        ),
        tempsEmplatat = 500,
    )
    log("Plat: $macarrons", Registre.Etiqueta.RESUM)
}