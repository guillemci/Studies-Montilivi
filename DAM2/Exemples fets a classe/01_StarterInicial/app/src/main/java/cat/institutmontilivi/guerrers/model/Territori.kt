package cat.institutmontilivi.guerrers.model

import kotlinx.serialization.Serializable

/**
 * Territori on s'estableixen els clans. El [clima] és coherent amb el [tipus]
 * (un desert sempre és desèrtic, una glacera sempre és polar...).
 *
 * La [grandariaKm2] va de 500 a 500.000 (amb dos decimals) i la [poblacio], de 2.500 a 10.000.000.
 * Les temperatures, en °C amb un decimal, van de -50.0 a 50.0, i la [temperaturaMinima] sempre és
 * menor o igual que la [temperaturaMaxima].
 * Tots els territoris tenen com a mínim un clan.
 */
@Serializable
data class Territori(
    val id: String,
    val nom: String,
    val ubicacioGeografica: String,
    val grandariaKm2: Double,
    val tipus: TipusTerritori,
    val recursosNaturals: List<String>,
    /** Ids dels clans establerts en aquest territori. */
    val idsClans: List<String>,
    val clima: Clima,
    /** Temperatura mínima de l'any, en °C. */
    val temperaturaMinima: Double,
    /** Temperatura màxima de l'any, en °C. */
    val temperaturaMaxima: Double,
    val poblacio: Int,
    val historia: String,
    /** URL d'una foto apaïsada de 400×250 (Picsum). */
    val foto: String,
    /**
     * URLs de 0 a 6 fotos per a una galeria (Picsum). N'hi ha d'apaïsades (400×250) i de verticals
     * (250×400), i algunes en blanc i negre: el carrusel ha de quedar bé amb totes.
     */
    val galeria: List<String> = emptyList(),
    /** URL d'un rectangle de 400×300 amb el text «Mapa de ...» (placehold.co): el mapa encara no s'ha dibuixat. */
    val mapa: String,
) {
    enum class TipusTerritori {
        MUNTANYA, PLA, COSTA, DESERT, SELVA, GLACIAR
    }

    enum class Clima {
        TEMPERAT, CONTINENTAL, MEDITERRANI, POLAR, TROPICAL, DESERTIC, MUNTANYOS
    }
}
