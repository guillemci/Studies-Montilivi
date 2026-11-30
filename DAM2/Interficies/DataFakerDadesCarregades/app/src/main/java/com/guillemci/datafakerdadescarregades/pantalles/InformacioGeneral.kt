package com.guillemci.datafakerdadescarregades.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.guillemci.datafakerdadescarregades.R
import com.guillemci.datafakerdadescarregades.comuns.FilaDeValor
import com.guillemci.datafakerdadescarregades.comuns.FilaInfo
import com.guillemci.datafakerdadescarregades.comuns.TitolDeSeccio
import com.guillemci.datafakerdadescarregades.comuns.colorDeTextSobre

@Preview(showBackground = true)
@Composable
fun PrevisualitzacioPecesComunes() {
    MaterialTheme {
       Column() {
           PecesComunes(Color.Black)
           PecesComunes(Color.White)
       }
    }
}

@Composable
fun PecesComunes(colorFons: Color) {
    val colorText = colorDeTextSobre(colorFons)

    Column(
        modifier = Modifier
            .background(colorFons)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TitolDeSeccio(
            titol = "Informació general",
            colorText = colorText
        )

        FilaInfo(
            etiqueta = "Empresa",
            valor = "Tech Solutions",
            colorText = colorText
        )

        FilaInfo(
            etiqueta = "Treballadors",
            valor = "120",
            colorText = colorText
        )

        FilaDeValor(
            icona = R.drawable.especialitat_so,
            text = R.string.especialitat_so,
            colorIcona = colorText,
            colorText = colorText
        )

        FilaDeValor(
            icona = R.drawable.especialitat_programacio,
            text = R.string.especialitat_programacio,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(8.dp),
            colorIcona = MaterialTheme.colorScheme.onPrimaryContainer,
            colorText = MaterialTheme.colorScheme.onPrimaryContainer
        )

        FilaDeValor(
            icona = R.drawable.genere_terror,
            text = R.string.genere_terror,
            modifier = Modifier
                .fillMaxWidth()
                .background(colorText)
                .padding(8.dp),
            colorIcona = colorFons,
            colorText = colorFons
        )
    }
}