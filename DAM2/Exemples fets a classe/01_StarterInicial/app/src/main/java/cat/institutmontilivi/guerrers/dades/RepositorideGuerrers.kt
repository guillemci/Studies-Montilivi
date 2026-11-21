package cat.institutmontilivi.guerrers.dades

import cat.institutmontilivi.guerrers.model.Clan
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.model.Territori

interface RepositoriDeGuerrers {
    suspend fun territoris(): List<Territori>
    suspend fun territori(id: String): Territori?
    suspend fun  clansDelTerritori(idTerritori:String) : List<Clan>
    suspend fun clans(): List<Clan>
    suspend fun clan(id: String): Clan?
    suspend fun guerrers(): List<Guerrer>
    suspend fun guerrer(id: String): Guerrer?
    suspend fun guerrersDelClan(idClan: String) : List<Guerrer>
}