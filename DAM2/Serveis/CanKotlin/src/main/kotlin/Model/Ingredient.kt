package org.example.Model

/**
 * Consisteix d'un ingredient necesari per fer el plat,
 * aquest necesita un temps de coccio, una zona on fer-se i un nom
 */
data class Ingredient(val nom: String, val tempsCoccio: Long, val recurs: TipusRecurs)
