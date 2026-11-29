package cat.institutmontilivi.guerrers.model

import kotlinx.serialization.Serializable

/**
 * Guerrer que pertany a un clan.
 *
 * Les estadístiques ([forsa], [resistencia], [atac], [defensa], [agilitat], [reputacio]) van
 * de 0 a 100; la [vida], d'1 a 100. L'[experiencia] va de 0 a 10.000 i determina el [rangMilitar]
 * i la [dataIncorporacio].
 */
@Serializable
data class Guerrer(
    val id: String,
    val nom: String,
    /** Nom de guerra; `null` si no en té. */
    val alias: String? = null,
    val idClan: String,
    /**
     * URL d'una imatge de 256×256 amb el [color] del guerrer de fons. Normalment és un avatar de
     * DiceBear, però alguns guerrers no tenen foto i en lloc seu hi ha les seves inicials
     * (UI Avatars). Ho diu [nomesInicials].
     */
    val foto: String,
    /** Color en format hexadecimal #RRGGBB. A Compose: `Color(android.graphics.Color.parseColor(color))` */
    val color: String,
    val motivacio: String = "",
    val historia: String,
    val enMissio: Boolean,
    val forsa: Int,
    val resistencia: Int,
    val atac: Int,
    val defensa: Int,
    val vida: Int,
    val agilitat: Int,
    val experiencia: Int,
    /**
     * Data en què va entrar al clan, en format AAAA-MM-DD (a Kotlin: `LocalDate.parse(dataIncorporacio)`).
     * Cada 1.000 punts d'[experiencia] són un any de servei, comptats fins a [Guerrer.DATA_ACTUAL].
     */
    val dataIncorporacio: String,
    val reputacio: Int,
    val habilitatsEspecials: List<Habilitat> = emptyList(),
    val equipament: List<Equipament> = emptyList(),
    val rangMilitar: Rang = Rang.NOVELL,
    val debilitats: List<String> = emptyList(),
    /** Batalles en què ha participat, ordenades de la més antiga a la més recent. */
    val historialBatalles: List<Batalla> = emptyList(),
) {
    val teAlias: Boolean get() = alias != null

    /** `true` si en lloc de foto només té les inicials (una imatge d'UI Avatars). */
    val nomesInicials: Boolean get() = foto.startsWith("https://ui-avatars.com/")

    companion object {
        /** El «dia d'avui» del món dels guerrers, en format AAAA-MM-DD. */
        const val DATA_ACTUAL = "1250-06-21"
    }

    enum class Rang {
        NOVELL, SOLDAT, VETERA, OFICIAL, CAP, GENERAL, LLEGENDA
    }

    enum class Equipament {
        ESPASA, DESTRAL, LLANSA, ARC, ARMADURA, ESCUT, CASC, CAVALL, POCIO_CURACIO, DAGA, MARTELL, FONA
    }

    enum class Habilitat {
        COMBAT, ESTRATEGIA, VIGILANCIA, ESPIONATGE, EXPLORACIO, MAGIA, CURACIO, SIGIL
    }

    /**
     * Batalla de l'historial d'un guerrer. La [data] és posterior a la [dataIncorporacio] del guerrer
     * i no passa de [DATA_ACTUAL].
     */
    @Serializable
    data class Batalla(
        val nom: String,
        /** Data de la batalla, en format AAAA-MM-DD. */
        val data: String,
        val resultat: Resultat,
        /** Id del clan contra qui es va lluitar; `null` si no era un clan (bandits, bèsties...). */
        val idClanEnemic: String? = null,
    ) {
        enum class Resultat {
            VICTORIA, DERROTA, EMPAT, RETIRADA
        }
    }
}
