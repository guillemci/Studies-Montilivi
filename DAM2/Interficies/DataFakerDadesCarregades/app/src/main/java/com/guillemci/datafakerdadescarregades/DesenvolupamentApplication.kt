package com.guillemci.datafakerdadescarregades

import android.app.Application
import com.guillemci.datafakerdadescarregades.dades.RepositoriDeDesenvolupament
import com.guillemci.datafakerdadescarregades.dades.RepositoriDeDesenvolupamentJson

class DesenvolupamentApplication : Application() {
    val repositori : RepositoriDeDesenvolupament by lazy { RepositoriDeDesenvolupamentJson(this)}
}