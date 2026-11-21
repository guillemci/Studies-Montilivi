package com.guillemci.datafakerdadescarregades.dades

import android.content.Context
import androidx.compose.animation.core.rememberTransition
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.example.Model.ConjuntDades

class RepositoriDeDesenvolupamentJson(val contexte : Context) : RepositoriDeDesenvolupament {
    private val json = Json {
        ignoreUnknownKeys = true
    }
    private var conjuntDades : ConjuntDades? = null

    private suspend fun dades(): ConjuntDades {

        conjuntDades?.let { return it }

        val resultat = withContext(Dispatchers.IO) {
            val text = contexte.applicationContext
                .resources.openRawResource(R.raw.conjuntfaker)
                .bufferedReader()
                .use{it.readText()}

            json.decodeFromString<ConjuntDades>(text)
        }

        conjuntDades = resultat
        return resultat
    }

    override suspend fun empresas(): List<Empresa> {
        return dades().empreses
    }

    override suspend fun equips(): List<Equip> {
        return dades().equips
    }

    override suspend fun jocs(): List<Joc> {
        return dades().jocs
    }

    override suspend fun equipsDeEmpresa(idEmpresa : String): List<Equip> {
        return dades().equips.filter { it.idsEmpresa == idEmpresa }
    }

    override suspend fun jocsDeEquip(idEquip : String): List<Joc> {
        return dades().jocs.filter { it.equip == idEquip }
    }

    override suspend fun empresaAmbId(id: String): Empresa? {
        return dades().empreses.firstOrNull { it.idEmpresa == id }
    }

    override suspend fun equipAmbId(id: String): Equip? {
        return dades().equips.firstOrNull { it.idEquip == id }
    }

    override suspend fun jocAmbId(id: String): Joc? {
        return dades().jocs.firstOrNull { it.idJoc == id }
    }
}