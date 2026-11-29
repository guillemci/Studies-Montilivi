package cat.guillemci.introducci_acompose_2

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "id:pixel_7")
@Composable
fun mostrarPreview() {
    menu(colors = llistaColors)
}

@Composable
fun menu(colors : MutableList<Coloret>) {
    var valorCamp1 by rememberSaveable { mutableStateOf("") }
    Column(modifier = Modifier
        .fillMaxSize()
        .safeDrawingPadding()
        .background(Color.Black),

    ) {
        Row(modifier = Modifier.fillMaxWidth().weight(1f).background(Color.Yellow)) {
            Column(modifier = Modifier.fillMaxSize().weight(2f).background(Color.Black),
                verticalArrangement = Arrangement.Bottom) {
                TextFieldDetallat(
                    nomTitol = "paraula",
                    valorExtern = valorCamp1,
                    onCanvi = {valorCamp1 = it},
                    modifier = Modifier.padding(10.dp)
                );
                TextFieldDetallat(
                    nomTitol = "paraula",
                    valorExtern = valorCamp1,
                    onCanvi = {valorCamp1 = it},
                    modifier = Modifier.padding(10.dp).fillMaxSize()
                );
            }
            Column(modifier = Modifier.fillMaxSize().weight(1.2f).background(Color.Blue)) {
                BotoReutilitzable(modifier = Modifier
                    .padding(10.dp)
                    .padding(vertical = 10.dp)
                    .fillMaxSize(),
                    text = "Esborra",
                    tamanyFont = 30
                )
            }
        }
        Row(modifier = Modifier.fillMaxWidth().weight(3.4f).padding(10.dp).background(Color.Red)) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(colors) {color -> CrearColor(color) }
            }
        }
    }
}

@Composable
fun CrearColor(color: Coloret) {
    Text(color.nom, modifier = Modifier.fillMaxSize())
}
