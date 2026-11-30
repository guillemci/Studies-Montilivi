package org.example.Generador

import org.example.Model.Genere
import org.example.Model.Joc
import org.example.Model.PEGI
import kotlin.random.Random


class GeneradorJoc(
    private val faker: FakerPlus
) {

    private fun aconseguirSistems(valor : Int = (1..7).random())
    = List (valor) {
        faker.projecte().sistemaOperatiu()
    }

    private fun aconseguirGeneres(valor : Int = (1..Genere.entries.size).random())
    = Genere.entries.shuffled().take(valor)

    private fun aconseguirPlataformes(valor : Int = (1..5).random())
    = List (valor) {
        faker.projecte().plataforma()
    }.distinct()

    private fun aconseguirReviews() = List ((1..50).random()) {
        faker.lorem().paragraph(10)
    }

    private fun historialPreu(preuActual : Float, totalCanvis : Int = (0..20).random()) : List<Float> {
        val llistaMutable: MutableList<Float> = mutableListOf(preuActual)

        llistaMutable.addAll(MutableList(totalCanvis) {
            preuActual - (-10..2).random()
        })

        return llistaMutable
    }

    private fun dlcs(total : Int = 7) = List((0..total).random()) {
        faker.projecte().dlc()
    }

    fun generarJocs(numero: Int) : List<Joc> {
        val jocs = List(numero) {
            GeneradorJoc(it + 1)
        }

        return jocs
    }

    private fun GeneradorJoc(numero : Int) : Joc {

        val importancia = faker.random().nextInt(100) < 30;

        val preu = if (importancia) Random.nextInt(2100, 10001) / 100f
        else Random.nextInt(200, 2001) / 100f

        return Joc(
            idJoc = "J-%03d".format(numero),
            nom = faker.videoGame().title(),
            estaEnDesenvolupament = faker.bool().bool(),
            esUnProjecteImportant = importancia,
            recursosGastats = (100..9000).random().toFloat(),
            generesJoc = aconseguirGeneres(),
            sistemesOperatius = aconseguirSistems(),
            plataformes = aconseguirPlataformes(),
            duracioMinuts = (30..(200 * 60)).random(),
            pegi = PEGI.entries.random(),
            reviews = aconseguirReviews(),
            jugadors = if (importancia) (50000..10000000).random() else (100..10000).random(),
            puntuacioMetacritic = if (importancia) (70..100).random() else (0..100).random(),
            dificultat = (1..10).random(),
            lore = faker.lorem().paragraph(150).take(5000),
            notaDesenvolupadors = faker.lorem().paragraph(18),
            preu = preu,
            historialPreus = historialPreu(preu),
            dlcs = dlcs(),
            equip = "",
            colorFons = String.format("#%06X", faker.number().numberBetween(0, 0xFFFFFF + 1)),
            fotoJoc = faker.internet().image()
        )
    }
}