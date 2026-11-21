package com.guillemci.datafakerdadescarregades.pantalla

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.guillemci.datafakerdadescarregades.DesenvolupamentApplication
import com.guillemci.datafakerdadescarregades.model.Linea

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview() {

}

@Composable
fun VistaDesenvolupamentEmpresas() {

    val resources = (LocalContext.current.applicationContext as DesenvolupamentApplication).repositori

    var llistaLinea = mutableListOf<Linea>()

    LaunchedEffect(Unit) {
        resources.empresas().forEach {
            llistaLinea.add(Linea(1, "IdEmpresa: ${it.idEmpresa}"))
        }
    }
}