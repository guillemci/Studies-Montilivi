package org.example.Generador

import Equip
import net.datafaker.Faker
import org.example.Model.Empresa
import org.example.Model.Joc
import java.util.Locale
import java.util.Random

class GeneradorPrincipal (
    private val faker : FakerPlus
) {
    fun generarEmpresas(numeroEmpresas: Int = 130): List<Empresa> {
        require(numeroEmpresas in 1..130) {
            "El numero ha d'estar entre 1 i 130"
        }

        val generadorEmpresa = GeneradorEmpresa(faker)

        return generadorEmpresa.GenerarEmpreses(numeroEmpresas);
    }

    fun generarEquips(numeroEquips: Int = 200): List<Equip> {
        require(numeroEquips in 1..200) {
            "El numero ha d'estar entre 1 i 200"
        }

        val generadorEquips = GeneradorEquips(faker)

        return generadorEquips.generarEquips(numeroEquips)
    }

    fun generarJocs(numeroJocs: Int = 400) : List<Joc> {
        require(numeroJocs in 1..3000) {
            "El numero ha d'estar entre 1 i 400"
        }

        val generadorJoc = GeneradorJoc(faker)

        return generadorJoc.generarJocs(numeroJocs)
    }

    fun relacionarEquips(empreses: List<Empresa>, equips: List<Equip>): List<Equip> {
        val relacionador = Relacionador(faker)

        return relacionador.relacionarEquips(empreses, equips)
    }

    fun relacionarJocs(equips: List<Equip>, jocs: List<Joc>): List<Joc> {
        val relacionador = Relacionador(faker)

        return relacionador.relacionarJocs(equips, jocs)
    }

    companion object {
        fun FactoryGeneradorPrincipal(llavor: Long, idioma: String, regio : String) : GeneradorPrincipal {
            @Suppress("DEPRECATION")
            val IDIOMA: Locale = Locale(idioma, "CAT")
            val faker = FakerPlus(llavor = llavor, IDIOMA = IDIOMA)

            return GeneradorPrincipal(faker)
        }
    }
}

class FakerPlus(val llavor: Long, val IDIOMA : Locale) : Faker(IDIOMA, Random(llavor)) {
    init {
        val yaml = requireNotNull(javaClass.getResource("/dades/dades.yml")) { "No es troba mon.yml" }
        addUrl(IDIOMA, yaml)
    }

    fun projecte(): ProveidorDeProjecte =
        getProvider(ProveidorDeProjecte::class.java) { f: Faker ->
            ProveidorDeProjecte(f)
        }
}
