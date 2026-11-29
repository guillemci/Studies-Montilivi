package cat.guillemci.myapplicrearcomposables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.guillemci.myapplicrearcomposables.ui.theme.MyAppliCrearComposablesTheme

@Composable
fun CampAmbEtiquetaAmbEstat(
    Etiqueta: String,
    valor: String,
    onCanvi: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = Etiqueta,
            color = Color.Green
        )

        TextField(
            value = valor,
            onValueChange = onCanvi,
            singleLine = true
        )
    }
}

@Composable
fun pantallaContacte(modifier: Modifier = Modifier) {
    var nom by rememberSaveable { mutableStateOf("") }
    var telefon by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.DarkGray)
            .padding(32.dp)
    ) {
        CampAmbEtiquetaAmbEstat(
            Etiqueta = "Nom",
            valor = nom,
            onCanvi = { nom = it }
        )

        CampAmbEtiquetaAmbEstat(
            Etiqueta = "Telèfon",
            valor = telefon,
            onCanvi = { telefon = it }
        )

        Button(
            onClick = {
                nom = ""
                telefon = ""
            }
        ) {
            Text("Buida")
        }
    }
}

@Preview
@Composable
fun CampEtiquetaPreview() {
    MyAppliCrearComposablesTheme {
        pantallaContacte()
    }
}