package cat.institutmontilivi.dades

import android.content.Context
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Clan
import cat.institutmontilivi.guerrers.model.ConjuntDeDades
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.model.Territori
import cat.irs.projecte.dades.RepositoriDeGuerrers
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json

class RepositoriDeGuerrersJson(val contexte: Context) : RepositoriDeGuerrers {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private var dades : ConjuntDeDades? = null

    private suspend fun dades(): ConjuntDeDades {

        dades?.let { return it }

        val resultat = withContext(Dispatchers.IO) {
            val text = contexte.applicationContext
                .resources.openRawResource(R.raw.dades)
                .bufferedReader()
                .use{it.readText()}

            json.decodeFromString<ConjuntDeDades>(text)
        }

        dades = resultat
        return resultat
    }

    override suspend fun territoris(): List<Territori> {
        return dades().territoris
    }

    override suspend fun territori(id: String): Territori? {
        return dades().territoris.firstOrNull { it.id == id }
    }

    override suspend fun clansDelTerritori(idTerritori: String): List<Clan> {
        return dades().clans.filter { it.idTerritori == idTerritori }
    }

    override suspend fun clans(): List<Clan> {
        return dades().clans
    }

    override suspend fun clan(id: String): Clan? {
        return dades().clans.firstOrNull { it.id == id }
    }

    override suspend fun guerrers(): List<Guerrer> {
        return dades().guerrers
    }

    override suspend fun guerrer(id: String): Guerrer? {
        return dades().guerrers.firstOrNull { it.id == id }
    }

    override suspend fun guerrersDelClan(idClan: String): List<Guerrer> {
        return dades().guerrers.filter { it.idClan == idClan }
    }

}