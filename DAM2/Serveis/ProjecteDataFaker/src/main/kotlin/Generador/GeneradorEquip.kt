package org.example.Generador

import Equip
import Especialitat
import TierEquip
import net.datafaker.Faker
import net.datafaker.providers.base.AbstractProvider


class ProveidorDeProjecte(faker: Faker) :
    AbstractProvider<Faker>(faker) {

    fun nomCompost(): String = resolve("equip.nom_compost")

    fun descripcio(): String = resolve("equip.descripcio")

    fun lider(): String = resolve("equip.lider")

    fun membre(): String = resolve("equip.membre")

    fun sistemaOperatiu() : String = resolve("joc.sistema_operatius")

    fun plataforma() : String = resolve("joc.plataformes_descarrega")

    fun dlc(): String = resolve("joc.dlc.nom_compost")
}

class GeneradorEquips(private val faker: FakerPlus)
{
    fun generarEquips(numero: Int) : List<Equip> {
        val equips = List(numero) {
            GenerarEquip(it + 1)
        }

        return equips
    }

    private fun GenerarEquip(numero : Int) : Equip {
        val tierEquip = faker.options().option(TierEquip::class.java)
        val especialitats = CrearEquip((nombreEspecialitats[tierEquip] ?: (1..4)).random())
        val estaActiu = (0..1).random() == 1


        val programadors = if (
            (conte(especialitats, Especialitat.TESTING) ||
            conte(especialitats, Especialitat.PROGRAMACIO)) && estaActiu
        )
            (nombreTreballadorsEquip[tierEquip] ?: (10..100) ).random()
        else
            0

        val dissenyadors = if (
            (conte(especialitats, Especialitat.DISSENY) ||
            conte(especialitats, Especialitat.GAMEPLAY) ||
            conte(especialitats, Especialitat.UI_UX)) && estaActiu
        )
            (nombreTreballadorsEquip[tierEquip] ?: (10..100)).random()
        else
            0

        val artistes = if (
            (conte(especialitats, Especialitat.ART) ||
            conte(especialitats, Especialitat.MODELATGE_3D) ||
            conte(especialitats, Especialitat.SO) ||
            conte(especialitats, Especialitat.MUSICA)) && estaActiu
        )
            (nombreTreballadorsEquip[tierEquip] ?: (10..50)).random()
        else
            0

        val animadors = if ((conte(especialitats, Especialitat.ANIMACIO )) && estaActiu)
            (nombreTreballadorsEquip[tierEquip] ?: (10..50)).random()
        else
            0

        val guionistes = if ((conte(especialitats, Especialitat.GUIO)) && estaActiu)
            (nombreTreballadorsEquip[tierEquip] ?: (10..50)).random()
        else
            0

        val testers = if ((conte(especialitats, Especialitat.TESTING)) && estaActiu)
            (nombreTreballadorsEquip[tierEquip] ?: (10..50)).random()
        else
            0

        val productors = if ((conte(especialitats, Especialitat.PRODUCCIO)) && estaActiu)
            (nombreTreballadorsEquip[tierEquip] ?: (10..50)).random()
        else
            0

        var membre : List<String> = List(programadors +
                    dissenyadors +
                    artistes +
                    animadors +
                    guionistes +
                    testers +
                    productors
        ) {
            faker.projecte().membre()
        }

        return Equip(
            idEquip = "E-%03d".format(numero),
            nomEquip = faker.projecte().nomCompost(),
            tierEquip = tierEquip,
            descripcio = faker.projecte().descripcio(),
            especialitatsEquip = especialitats,
            liderEquip = faker.projecte().lider(),
            membres = membre,
            pressupostAnual = (presupostAnual[tierEquip] ?: (1_000..5_000))
                .random()
                .toDouble(),
            projectesCompletats = (1..20).random(),
            programadors = programadors,
            dissenyadors = dissenyadors,
            artistes = artistes,
            animadors = animadors,
            guionistes = guionistes,
            testers = testers,
            productors = productors,
            antiguitatMitjana = (antiguitatMitjana[tierEquip] ?: (1..5)).random(),
            estaActiu = estaActiu,
            idsEmpresa = "",
            idsJocsEquip = mutableListOf(),
            fotoEquip = faker.internet().image()
        )
    }

    private fun conte(especialitats : List<Especialitat> ,especialitat : Especialitat) : Boolean {
        return especialitats.contains(Especialitat.TESTING)
    }

    private fun CrearEquip(numero: Int) : List<Especialitat> {
        return Especialitat.entries.shuffled().take(numero)
    }

    private val nombreEspecialitats = mapOf(
        TierEquip.STANDARD to (1..4),
        TierEquip.AVANCAT to (5..7),
        TierEquip.EXPERT to (7..9),
        TierEquip.ELIT to (10..Especialitat.entries.size),
    )

    private val nombreTreballadorsEquip = mapOf(
        TierEquip.STANDARD to (2..8),
        TierEquip.AVANCAT to (10..12),
        TierEquip.EXPERT to (20..30),
        TierEquip.ELIT to (30..35)
    )

    private val presupostAnual = mapOf(
        TierEquip.STANDARD to (20_000..80_000),
        TierEquip.AVANCAT to (300_000..800_000),
        TierEquip.EXPERT to (1_000_000..3_000_000),
        TierEquip.ELIT to (4_000_000..10_000_000),
    )

    private val antiguitatMitjana = mapOf(
        TierEquip.STANDARD to (1..3),
        TierEquip.AVANCAT to (2..6),
        TierEquip.EXPERT to (4..10),
        TierEquip.ELIT to (5..15),
    )
}