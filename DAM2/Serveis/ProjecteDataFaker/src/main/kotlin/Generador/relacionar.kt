package org.example.Generador

import Equip
import org.example.Model.Empresa
import org.example.Model.Joc
import kotlin.collections.mapIndexed

class Relacionador(private val faker: FakerPlus) {
    fun relacionarEquips(empreses: List<Empresa>, equips: List<Equip>): List<Equip> {
        return equips.mapIndexed { posicio, equip ->
            val pare = triaPare(posicio, empreses)
            pare.idsEquip.add(equip.idEquip)
            equip.copy(idsEmpresa = pare.idEmpresa)
        }
    }

    fun relacionarJocs(equips: List<Equip>, jocs: List<Joc>): List<Joc> {
        return jocs.mapIndexed { posicio, joc ->
            val pare = triaPare(posicio, equips)
            pare.idsJocsEquip.add(joc.idJoc)
            joc.copy(equip = pare.idEquip)
        }
    }

    private fun <T> triaPare(posicio: Int, pares: List<T>): T =
        pares.getOrElse(posicio) { faker.options().nextElement(pares) }
}