package cat.institutmontilivi.guerrers

import android.app.Application
import cat.institutmontilivi.guerrers.dades.RepositoriDeGuerrers
import cat.institutmontilivi.guerrers.dades.RepositoriDeGuerrersJSON

class GuerrersApplication : Application() {
    //var registre: Int = 0
    val repositori : RepositoriDeGuerrers by lazy {RepositoriDeGuerrersJSON(this)}
}