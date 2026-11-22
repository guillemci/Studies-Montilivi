package com.guillemci.datafakerdadescarregades.pantalla

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.guillemci.datafakerdadescarregades.DesenvolupamentApplication

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview() {
    VistaDesenvolupamentEmpresas()
}



data class Linea(
    val numeroLinea : Int,
    //val Element : EsNivellDeMostra
    val text : String
)

@Composable
fun VistaDesenvolupamentEmpresas() {

    val resources = (LocalContext.current.applicationContext as DesenvolupamentApplication).repositori

    var llistaLinea by remember { mutableStateOf<List<Linea>>(emptyList()) }

    var carregat by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        val llistaLinea_ = mutableListOf<Linea>()

        resources.empresas().forEach {
            llistaLinea_.add(Linea(1, "IdEmpresa: ${it.idEmpresa} · NomEmpresa: ${it.nomEmpresa}"))

            resources.equipsDeEmpresa(it.idEmpresa).forEach {
                llistaLinea_.add(Linea(2, "IdEquip: ${it.idEquip} · NomEquip: ${it.nomEquip} · TotalJocs ${it.idsJocsEquip.size}"))

                resources.jocsDeEquip(it.idEquip).forEach {
                    llistaLinea_.add(Linea(3, "IdJoc: ${it.idJoc} · NomJoc: ${if (it.esUnProjecteImportant) "(important) " else ""}${it.nom} · ${it.jugadors} "))
                }
            }
        }

        llistaLinea = llistaLinea_
        carregat = true
    }

    if (carregat) {
        LazyColumn(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
            items(llistaLinea) {
                Text(text = it.text, modifier = Modifier.
                    background(
                        if (it.numeroLinea == 1)
                            MaterialTheme.colorScheme.primary
                        else if (it.numeroLinea == 2)
                            MaterialTheme.colorScheme.secondary
                        else
                            MaterialTheme.colorScheme.tertiary
                    )
                        .fillMaxSize()
                        .padding(start = (it.numeroLinea * 24).dp)
                    ,
                    style = when (it.numeroLinea) {
                        1 -> MaterialTheme.typography.titleLarge
                        2 -> MaterialTheme.typography.titleMedium
                        else -> MaterialTheme.typography.titleSmall
                    },

                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
    else {
        Text("S'esta carregant")
    }
}