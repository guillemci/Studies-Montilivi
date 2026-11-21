package org.example

import Equip
import org.example.Generador.GeneradorPrincipal.Companion.FactoryGeneradorPrincipal
import org.example.Model.ConjuntDades
import org.example.Model.Empresa
import org.example.Model.Joc
import org.example.serializer.GeneradorJson.Companion.generarClasse
import org.example.serializer.GeneradorJson.Companion.generarLlista

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val generador = FactoryGeneradorPrincipal(2025,"ca","CAT");

    val empresas : List<Empresa> = generador.generarEmpresas(100)

    val equipsSols : List<Equip> = generador.generarEquips(200)

    val jocsSols : List<Joc> = generador.generarJocs(400)

    val equips = generador.relacionarEquips(empresas, equipsSols)
    val jocs = generador.relacionarJocs(equips, jocsSols)

    val conjuntDades = ConjuntDades(empresas, equips, jocs)

    generarClasse(conjuntDades, "conjuntDadesFaker.json")



}