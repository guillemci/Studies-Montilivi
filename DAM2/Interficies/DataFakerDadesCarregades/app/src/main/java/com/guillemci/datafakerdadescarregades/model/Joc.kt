package cat.institutmontilivi.guerrers.model

import com.guillemci.datafakerdadescarregades.model.EsNivellDeMostra
import kotlinx.serialization.Serializable

/**
 * Videojoc creat per un equip (Nivell 3).
 *
 * Es relaciona amb el seu equip de nivell 2 a través de l'atribut [equip] (id de l'equip).
 * La [duracioMinuts] va de 0 a 10.000 minuts, la [puntuacioMetacritic] de 0 a 100,
 * i la [dificultat] de l'1 al 10. El [preu] va de 0.0 a 100.0.
 */
@Serializable
data class Joc (
    val idJoc: String,
    val nom: String,
    val estaEnDesenvolupament: Boolean,
    val esUnProjecteImportant: Boolean,
    val recursosGastats: Float,
    val generesJoc: List<Genere> = emptyList(),
    val sistemesOperatius: List<String> = emptyList(),
    val plataformes: List<String> = emptyList(),
    val duracioMinuts: Int,
    val pegi: PEGI,
    val reviews: List<String> = emptyList(),
    val jugadors: Int,
    val puntuacioMetacritic: Int,
    val dificultat: Int,
    val lore: String,
    val notaDesenvolupadors: String,
    val preu: Float,
    val historialPreus: List<Float> = emptyList(),
    val dlcs: List<String> = emptyList(),
    val equip: String,
)  : EsNivellDeMostra {
    @Serializable
    enum class Genere {
        ACCIO,
        AVENTURA,
        ROL,
        ESTRATEGIA,
        SIMULACIO,
        ESPORTS,
        CARRERES,
        PLATAFORMES,
        PUZZLE,
        TERROR,
        SUPERVIVENCIA,
        MUSICAL
    }

    @Serializable
    enum class PEGI {
        PEGI_3,
        PEGI_7,
        PEGI_12,
        PEGI_16,
        PEGI_18
    }
}