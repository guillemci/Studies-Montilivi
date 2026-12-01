package org.example.Model

/**
 * Es tracta d'un plat preparat de menjar, aquest té una llista d'ingredients, un nom i un temps de empleament
 */
data class Plat(val nom: String, val ingredients: List<Ingredient>, val tempsEmplatat: Long)