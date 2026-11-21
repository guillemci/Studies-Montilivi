package org.example.Model

import Equip
import kotlinx.serialization.Serializable

@Serializable
data class ConjuntDades (
    val empreses : List<Empresa>,
    val equips : List<Equip>,
    val jocs : List<Joc>
)