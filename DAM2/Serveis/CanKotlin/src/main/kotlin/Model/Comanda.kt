package org.example.Model

/**
 * Representa una comanda feta per part d'un client, aquesta te una Id i un conjunt de plats
 */
data class Comanda(val id: Int, val plats: List<Plat>)
