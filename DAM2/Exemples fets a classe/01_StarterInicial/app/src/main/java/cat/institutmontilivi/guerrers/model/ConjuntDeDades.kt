package cat.institutmontilivi.guerrers.model

import kotlinx.serialization.Serializable

/**
 * Contingut complet del fitxer dades.json: les tres llistes, ja relacionades entre elles.
 */
@Serializable
data class ConjuntDeDades(
    val territoris: List<Territori>,
    val clans: List<Clan>,
    val guerrers: List<Guerrer>,
)
