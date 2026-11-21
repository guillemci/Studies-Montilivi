package cat.institutmontilivi.guerrers.model

import kotlinx.serialization.Serializable

/**
 * Clan de guerrers, establert en un territori.
 *
 * Les relacions són coherents: el [idLider] és un dels [idsMembres], els membres tenen aquest clan
 * com a `idClan`, i si el clan A és enemic (o aliat) de B, B també ho és d'A.
 * Els indicadors ([reputacioGlobal] ... [habilitatDiplomatica]) van de 0 a 100.
 * L'[anyDeFundacio] va del 255 al 1214 i els [recursosEconomics], de 1.000 a 2.000.000 monedes.
 * El [prestigi] va de 0.0 a 5.0 en passos de 0.5 (per mostrar-lo amb estrelles i mitges estrelles).
 */
@Serializable
data class Clan(
    val id: String,
    val nom: String,
    val origen: String,
    val idTerritori: String,
    val lema: String,
    /** URL d'un escut de 200×200 dibuixat amb figures geomètriques (DiceBear, estil "shapes"). */
    val escut: String,
    val anyDeFundacio: Int,
    val historia: String,
    val filosofia: Filosofia,
    /** Id del guerrer que lidera el clan. */
    val idLider: String,
    /** Ids dels guerrers del clan. */
    val idsMembres: List<String>,
    /** Ids dels clans enemics. */
    val idsEnemics: List<String>,
    /** Ids dels clans aliats. */
    val idsAliats: List<String>,
    val recursosEconomics: Int,
    val tecnologiesAvancades: Boolean,
    val tradicions: List<Tradicio>,
    val idiomaPrincipal: String,
    val religioPredominant: String,
    val festivitatsImportants: List<String>,
    val relacionsInternacionals: List<String>,
    val reputacioGlobal: Int,
    val influenciaPolitica: Int,
    val capacitatMilitar: Int,
    val nivellTecnologic: Int,
    val estabilitatEconomica: Int,
    val desenvolupamentCultural: Int,
    val benestarGeneral: Int,
    val habilitatDiplomatica: Int,
    val prestigi: Double,
) {
    enum class Filosofia {
        HONOR, PODER, SAVIESA, LLEIALTAT, LLIBERTAT, JUSTICIA, VALOR, COMPASSIO
    }

    enum class Tradicio {
        RELIGIOSA, MILITAR, SOCIAL, CULTURAL, FESTIVA
    }
}
