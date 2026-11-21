package cat.institutmontilivi.guerrers.model

import com.guillemci.datafakerdadescarregades.model.EsNivellDeMostra
import kotlinx.serialization.Serializable

/**
 * Equip de treball pertanyent a una empresa (Nivell 2).
 *
 * Conté l'identificador del seu pare de nivell 1 mitjançant [idsEmpresa] i la llista de jocs
 * desenvolupats a través de [idsJocsEquip].
 * El [pressupostAnual] va de 10.000 a 50.000.000 i l'[antiguitatMitjana] de 0 a 30 anys.
 * Els comptadors de rols (programadors, dissenyadors, etc.) van de 0 a 500.
 */
@Serializable
data class Equip(
    val idEquip: String,
    val nomEquip: String,
    val tierEquip: TierEquip,
    val descripcio: String,
    val especialitatsEquip: List<Especialitat> = emptyList(),
    val liderEquip: String,
    val membres: List<String> = emptyList(),
    val pressupostAnual: Double,
    val projectesCompletats: Int,
    val antiguitatMitjana: Int,
    val programadors: Int,
    val dissenyadors: Int,
    val artistes: Int,
    val animadors: Int,
    val guionistes: Int,
    val testers: Int,
    val productors: Int,
    val estaActiu: Boolean,
    val idsEmpresa: String,
    val idsJocsEquip: List<String> = emptyList(),
) : EsNivellDeMostra {
    val totalTreballadors: Int
        get() = membres.size

    @Serializable
    enum class Especialitat {
        PROGRAMACIO,
        DISSENY,
        ART,
        ANIMACIO,
        GUIO,
        TESTING,
        PRODUCCIO,
        SO,
        MUSICA,
        GAMEPLAY,
        MODELATGE_3D,
        UI_UX
    }

    @Serializable
    enum class TierEquip {
        ELIT,
        EXPERT,
        AVANCAT,
        STANDARD
    }
}