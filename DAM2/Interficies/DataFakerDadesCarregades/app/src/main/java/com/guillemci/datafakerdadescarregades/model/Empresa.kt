package cat.institutmontilivi.guerrers.model

import com.guillemci.datafakerdadescarregades.model.EsNivellDeMostra
import kotlinx.serialization.Serializable

/**
 * Empresa del sector de videojocs (Nivell 1).
 *
 * Té una relació jeràrquica amb els equips que depenen d'ella mitjançant [idsEquip].
 * El [nombreTreballadors] va de 1 a 100.000 i la [facturacioAnualEstimada] de 0.0 a 10.000.000.000.0.
 * L'[anyCreacio] va de 1950 a 2026.
 */
@Serializable
data class Empresa(
    val idEmpresa: String,
    val nomEmpresa: String,
    val nomLegal: String,
    val descripcio: String,
    val CEO: String,
    val nombreTreballadors: Int,
    val tipusEmpresa: TipusEmpresa,
    val sectorEconomic: String = "",
    val activitats: String,
    val anyCreacio: Int,
    val facturacioAnualEstimada: Float,
    val ubicacio: String,
    val abastGeografic: List<String> = emptyList(),
    val webOficial: String,
    val logoEmpresa: String,
    val xarxesSocials: List<String> = emptyList(),
    val estatEmpresa: EstatEmpresa,
    val idsCompetencia: List<String> = emptyList(),
    val idsEquip: List<String> = emptyList(),
) : EsNivellDeMostra {
    @Serializable
    enum class TipusEmpresa {
        DESENVOLUPADORA,
        DISTRIBUIDORA,
        DESENVOLUPADORA_I_DISTRIBUIDORA,
        EDITORA,
        ESTUDI_INDEPENDENT,
        SUBSIDIARIA,
        EMPRESA_DE_SERVEIS,
        EMPRESA_TECNOLOGICA,
        MULTINACIONAL,
        STARTUP,
        ALTRA
    }

    @Serializable
    enum class EstatEmpresa {
        ACTIVA,
        INACTIVA,
        EN_BANCARROTA,
        EN_REESTRUCTURACIO,
        ADQUIRIDA,
        FUSIONADA,
        TANCADA
    }
}