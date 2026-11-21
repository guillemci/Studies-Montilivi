package com.guillemci.datafakerdadescarregades.dades

import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc

interface RepositoriDeDesenvolupament {
    suspend fun empresas() : List<Empresa>
    suspend fun equips() : List<Equip>
    suspend fun jocs() : List<Joc>

    suspend fun equipsDeEmpresa(idEmpresa : String) : List<Equip>
    suspend fun jocsDeEquip(idEquip : String) : List<Joc>

    suspend fun empresaAmbId(id : String) : Empresa?
    suspend fun equipAmbId(id : String) : Equip?
    suspend fun jocAmbId(id : String) : Joc?
}