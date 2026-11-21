package org.example.Model

import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import kotlinx.serialization.Serializable

@Serializable
data class ConjuntDades (
    val empreses : List<Empresa>,
    val equips : List<Equip>,
    val jocs : List<Joc>
)