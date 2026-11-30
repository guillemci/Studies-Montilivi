package com.guillemci.datafakerdadescarregades.pantalles

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.comuns.CapsalerAambDetall
import com.guillemci.datafakerdadescarregades.comuns.FilaInfo
import com.guillemci.datafakerdadescarregades.comuns.ImatgeRodona
import com.guillemci.datafakerdadescarregades.comuns.TitolDeSeccio
import com.guillemci.datafakerdadescarregades.comuns.colorDesDeHex
import com.guillemci.datafakerdadescarregades.dades.DadesDeMostra

private val PaddingSeccio = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)

@Composable
fun ContingutJoc(joc: Joc, equip: Equip?, modifier: Modifier = Modifier) {
    Column() {
        CapsalerAambDetall(
            titol = joc.nom,
            subtitol = equip?.nomEquip ?: "Nom d'equip no registrat",
            slotImatge = {
                ImatgeRodona(
                    url = joc.imatge,
                    descripcio = "Imatge de ${joc.nom}",
                    esUnProjecteImportant = joc.esUnProjecteImportant
                )
            },
            colorDeFons = colorDesDeHex(joc.colorFons)
        )

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            TitolDeSeccio("Dades generals", PaddingSeccio)
            FilaInfo("Estat:", if (joc.estaEnDesenvolupament) "En desenvolupament" else "Publicat")
            FilaInfo("Gèneres:", joc.generesJoc.joinToString().ifEmpty { "-" })
            FilaInfo("Plataformes:", joc.plataformes.joinToString().ifEmpty { "-" })
            FilaInfo("Sistemes operatius:", joc.sistemesOperatius.joinToString().ifEmpty { "-" })
            FilaInfo("PEGI:", joc.pegi.toString())
            FilaInfo("Dificultat:", "${joc.dificultat}/10")
            FilaInfo("Durada:", "${joc.duracioMinuts} min")

            TitolDeSeccio("Mercat", PaddingSeccio)
            FilaInfo("Preu:", "${joc.preu} €")
            FilaInfo("Jugadors:", joc.jugadors.toString())
            FilaInfo("Metacritic:", joc.puntuacioMetacritic.toString())
            FilaInfo("DLCs:", joc.dlcs.joinToString().ifEmpty { "-" })

            TitolDeSeccio("Lore", PaddingSeccio)
            Text(
                text = joc.lore.ifBlank { "Sense lore" },
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}

@Composable
fun ContingutEquip(equip: Equip, empresa: Empresa?, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        CapsalerAambDetall(
            titol = equip.nomEquip,
            subtitol = equip.descripcio,
            slotImatge = {
                ImatgeRodona(
                    url = equip.imatge,
                    descripcio = "Imatge de ${equip.nomEquip}",
                    esUnProjecteImportant = equip.estaActiu
                )
            }
        )

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            TitolDeSeccio("Dades de l'equip", PaddingSeccio)
            FilaInfo("Líder:", equip.liderEquip)
            FilaInfo("Empresa:", empresa?.nomEmpresa ?: "-")
            FilaInfo("Tier:", equip.tierEquip.toString())
            FilaInfo("Actiu:", if (equip.estaActiu) "Sí" else "No")
            FilaInfo("Pressupost:", "${equip.pressupostAnual} €")
            FilaInfo("Projectes:", equip.projectesCompletats.toString())
            FilaInfo("Antiguitat mitjana:", "${equip.antiguitatMitjana} anys")

            TitolDeSeccio("Composició", PaddingSeccio)
            FilaInfo("Programadors:", equip.programadors.toString())
            FilaInfo("Dissenyadors:", equip.dissenyadors.toString())
            FilaInfo("Artistes:", equip.artistes.toString())
            FilaInfo("Animadors:", equip.animadors.toString())
            FilaInfo("Guionistes:", equip.guionistes.toString())
            FilaInfo("Testers:", equip.testers.toString())
            FilaInfo("Productors:", equip.productors.toString())
            FilaInfo("Membres:", equip.membres.joinToString())
        }
    }
}

@Composable
fun ContingutEmpresa(empresa: Empresa, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        CapsalerAambDetall(
            titol = empresa.nomEmpresa,
            subtitol = empresa.descripcio,
            slotImatge = {
                ImatgeRodona(
                    url = empresa.logoEmpresa,
                    descripcio = "Logo de ${empresa.nomEmpresa}",
                    esUnProjecteImportant = empresa.estatEmpresa == Empresa.EstatEmpresa.ACTIVA
                )
            }
        )

        Column(modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            TitolDeSeccio("Dades de l'empresa", PaddingSeccio)
            FilaInfo("Nom legal:", empresa.nomLegal)
            FilaInfo("CEO:", empresa.CEO)
            FilaInfo("Tipus:", empresa.tipusEmpresa.toString())
            FilaInfo("Sector:", empresa.sectorEconomic)
            FilaInfo("Treballadors:", empresa.nombreTreballadors.toString())
            FilaInfo("Any de creació:", empresa.anyCreacio.toString())
            FilaInfo("Facturació anual:", "${empresa.facturacioAnualEstimada} €")
            FilaInfo("Ubicació:", empresa.ubicacio)
            FilaInfo("Web:", empresa.webOficial)

            TitolDeSeccio("Estat", PaddingSeccio)
            FilaInfo("Estat:", empresa.estatEmpresa.toString())
            FilaInfo("Abast:", empresa.abastGeografic.joinToString().ifEmpty { "-" })
            FilaInfo("Xarxes:", empresa.xarxesSocials.joinToString().ifEmpty { "-" })
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaJoc() {
    val joc = DadesDeMostra.jocs[0]
    ContingutJoc(joc, DadesDeMostra.equips.firstOrNull { it.idEquip == joc.equip })
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaJocVuit() {
    val joc = DadesDeMostra.jocs[1]
    ContingutJoc(joc, DadesDeMostra.equips.firstOrNull { it.idEquip == joc.equip })
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaJocLlarg() {
    val joc = DadesDeMostra.jocs[2]
    ContingutJoc(joc, DadesDeMostra.equips.firstOrNull { it.idEquip == joc.equip })
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaEquip() {
    val equip = DadesDeMostra.equips[0]
    ContingutEquip(equip, DadesDeMostra.empreses.firstOrNull { it.idEmpresa == equip.idsEmpresa })
}

@Preview(showBackground = true)
@Composable
fun PreviewPantallaEmpresa() {
    ContingutEmpresa(DadesDeMostra.empreses[0])
}