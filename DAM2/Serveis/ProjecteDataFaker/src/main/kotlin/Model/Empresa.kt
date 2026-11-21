package org.example.Model

import Equip
import kotlinx.serialization.Serializable
import java.util.Collections.emptyList

@Serializable
data class Empresa(
    //Identificacio
    val idEmpresa: String,
    val nomEmpresa: String,
    val nomLegal: String,
    val descripcio: String,

    //Direccio i estructura
    val CEO: String,
    val nombreTreballadors: Int, //FER

    //Classificacio
    val tipusEmpresa: TipusEmpresa,
    val sectorEconomic: String = "",
    val activitats: String,

    //Historia i finances
    val anyCreacio: Int,
    val facturacioAnualEstimada: Float,

    //Ubicacio i abast
    val ubicacio: String,
    val abastGeografic: List<String>,

    //Presencia digital
    val webOficial: String,
    val logoEmpresa: String,
    val xarxesSocials: List<String>,

    //Relacions i estat
    val estatEmpresa: EstatEmpresa,

    //Relacions classes
    val idsCompetencia: List<String> = emptyList(),
    val idsEquip: MutableList<String> = mutableListOf(), //FER

    //FER: TOTAL TREBALLADORS DE LA EMPRESA
)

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

enum class EstatEmpresa {
    ACTIVA,
    INACTIVA,
    EN_BANCARROTA,
    EN_REESTRUCTURACIO,
    ADQUIRIDA,
    FUSIONADA,
    TANCADA
}