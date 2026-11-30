package org.example.Model

import Equip
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class Joc(
    //Identificacio
    val idJoc: String,
    val nom: String,

    //Desenvolupament
    val estaEnDesenvolupament: Boolean,
    val esUnProjecteImportant: Boolean,
    val recursosGastats: Float,

    //Característiques
    val generesJoc: List<Genere>,
    val sistemesOperatius: List<String>,
    val plataformes: List<String>,
    val duracioMinuts: Int,
    val pegi: PEGI,

    //Valoracions i jugadors
    val reviews: List<String>,
    val jugadors: Int,
    val puntuacioMetacritic: Int,
    val dificultat: Int,
    val lore: String,
    val notaDesenvolupadors: String,


    //Economia
    val preu: Float,
    val historialPreus: List<Float>,
    val dlcs: List<String>,

    //Relacions classes
    val equip: String,

    //altres
    val colorFons: String,
    val fotoJoc: String
)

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

enum class PEGI {
    PEGI_3,
    PEGI_7,
    PEGI_12,
    PEGI_16,
    PEGI_18
}