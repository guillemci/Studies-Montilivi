package org.example.Generador

import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonElement
import net.datafaker.transformations.Field.field
import net.datafaker.transformations.JsonTransformer
import net.datafaker.transformations.Schema
import net.datafaker.transformations.SimpleField
import org.example.Model.Empresa
import org.example.Model.EstatEmpresa
import org.example.Model.TipusEmpresa

class GeneradorEmpresa(private val faker: FakerPlus) {
    private val nombreTreballadors = mapOf(
        TipusEmpresa.DESENVOLUPADORA to (50..300).random(),
        TipusEmpresa.DISTRIBUIDORA to (20..150).random(),
        TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA to (100..600).random(),
        TipusEmpresa.EDITORA to (5..80).random(),
        TipusEmpresa.ESTUDI_INDEPENDENT to (2..25).random(),
        TipusEmpresa.SUBSIDIARIA to (50..500).random(),
        TipusEmpresa.EMPRESA_DE_SERVEIS to (10..200).random(),
        TipusEmpresa.EMPRESA_TECNOLOGICA to (30..400).random(),
        TipusEmpresa.MULTINACIONAL to (1000..15000).random(),
        TipusEmpresa.STARTUP to (2..30).random(),
        TipusEmpresa.ALTRA to (5..100).random()
    )

    private val anyCreacio = mapOf(
        TipusEmpresa.DESENVOLUPADORA to (1980..2025).random(),
        TipusEmpresa.DISTRIBUIDORA to (1950..2025).random(),
        TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA to (1970..2025).random(),
        TipusEmpresa.EDITORA to (1920..2025).random(),
        TipusEmpresa.ESTUDI_INDEPENDENT to (1990..2025).random(),
        TipusEmpresa.SUBSIDIARIA to (1960..2025).random(),
        TipusEmpresa.EMPRESA_DE_SERVEIS to (1970..2025).random(),
        TipusEmpresa.EMPRESA_TECNOLOGICA to (1980..2025).random(),
        TipusEmpresa.MULTINACIONAL to (1850..2025).random(),
        TipusEmpresa.STARTUP to (2015..2025).random(),
        TipusEmpresa.ALTRA to (1950..2025).random()
    )

    private val NOMS_BASE_EMPRESES = listOf(
        "S.L.", "S.A.", "S.L.U.", "CORP", "STUDIOS",
        "INC.", "LLC", "GmbH", "Ltd.", "ENTERPRISES",
        "TECH", "GAMES", "LABS", "GLOBAL", "GROUP",
        "SOLUTIONS", "INTERACTIVE", "DIGITAL", "SYSTEMS"
    )

    private val facturacioAnualEstimada = mapOf(
        TipusEmpresa.DESENVOLUPADORA to (500_000..20_000_000).random().toFloat(),
        TipusEmpresa.DISTRIBUIDORA to (1_000_000..50_000_000).random().toFloat(),
        TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA to (5_000_000..100_000_000).random().toFloat(),
        TipusEmpresa.EDITORA to (100_000..10_000_000).random().toFloat(),
        TipusEmpresa.ESTUDI_INDEPENDENT to (50_000..2_000_000).random().toFloat(),
        TipusEmpresa.SUBSIDIARIA to (2_000_000..80_000_000).random().toFloat(),
        TipusEmpresa.EMPRESA_DE_SERVEIS to (200_000..30_000_000).random().toFloat(),
        TipusEmpresa.EMPRESA_TECNOLOGICA to (1_000_000..100_000_000).random().toFloat(),
        TipusEmpresa.MULTINACIONAL to (100_000_000..10_000_000_000).random().toFloat(),
        TipusEmpresa.STARTUP to (10_000..1_000_000).random().toFloat(),
        TipusEmpresa.ALTRA to (100_000..15_000_000).random().toFloat()
    )

    private val numeroAbastGeografic = mapOf(
        TipusEmpresa.DESENVOLUPADORA to (1..15).random(),
        TipusEmpresa.DISTRIBUIDORA to (1..30).random(),
        TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA to (2..40).random(),
        TipusEmpresa.EDITORA to (1..20).random(),
        TipusEmpresa.ESTUDI_INDEPENDENT to (1..5).random(),
        TipusEmpresa.SUBSIDIARIA to (1..10).random(),
        TipusEmpresa.EMPRESA_DE_SERVEIS to (1..15).random(),
        TipusEmpresa.EMPRESA_TECNOLOGICA to (1..50).random(),
        TipusEmpresa.MULTINACIONAL to (10..100).random(),
        TipusEmpresa.STARTUP to (1..3).random(),
        TipusEmpresa.ALTRA to (1..10).random()
    )

    private fun aconseguirAbastGeografic(numero : Int) : List<String> {
        return List (numero) {
            faker.country().name()
        }
    }

     fun GenerarEmpreses(numero : Int) : List<Empresa> {

        val esbossos = List(numero) {
            EsbosEmpresa (
                numero = it + 1,
                tipus = faker.options().option(TipusEmpresa::class.java),
                estat = faker.options().option(EstatEmpresa::class.java),
                nomEmpresa = faker.company().name()
            )
        }

        val transformador = JsonTransformer.builder<EsbosEmpresa>().build()

        val text = transformador.generate(
            esbossos,
            Esquema()
        )

        return Json.decodeFromString(
            ListSerializer(Empresa.serializer()),
            text
        )
    }

    private data class EsbosEmpresa(val numero: Int, val nomEmpresa: String, val tipus: TipusEmpresa, val estat : EstatEmpresa)

    private fun camp(nom : String, lambda : (EsbosEmpresa) -> Any ) : SimpleField<EsbosEmpresa, Any> = field(nom, lambda)

    private fun Esquema() : Schema<EsbosEmpresa, Any> = Schema.of(
        camp("idEmpresa") { "J%03d".format(it.numero) },
        camp("nomEmpresa") { it.nomEmpresa },
        camp("nomLegal") { it.nomEmpresa + NOMS_BASE_EMPRESES[(0..NOMS_BASE_EMPRESES.size - 1).random()] },
        camp("descripcio") { faker.lorem().paragraph() },

        camp("CEO") { faker.name() },
        /*potser canivar, sembla propietat calculada*/
        camp("nombreTreballadors") {
            if (it.estat != EstatEmpresa.EN_BANCARROTA ) {
                nombreTreballadors[it.tipus] ?: 0
            } else {
                0
            }
        },

        camp("tipusEmpresa") { it.tipus },
        camp("estatEmpresa") { it.estat },
        camp("activitats") { faker.company().profession() },

        camp("anyCreacio") { anyCreacio[it.tipus] ?: 1980 },
        camp("facturacioAnualEstimada") { facturacioAnualEstimada[it.tipus] ?: 0 },

        camp("ubicacio") { faker.country().name() },
        camp("abastGeografic") {
            if (it.estat != EstatEmpresa.EN_BANCARROTA)
                aconseguirAbastGeografic(numeroAbastGeografic[it.tipus] ?: 0)
            else
                emptyList()
        },

        camp("webOficial") {
            faker.company().url()
        },
        camp("logoEmpresa") {
            faker.company().logo()
        },
        camp("xarxesSocials") {
            listOf(
                "https://www.linkedin.com",
                "https://www.instagram.com",
                "https://www.facebook.com",
                "https://x.com"
            ).take((1..4).random())
        },
    )
}