package cat.guillemci.runningfromyourdimons

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.guillemci.runningfromyourdimons.ui.theme.RunningFromYourDimonsTheme
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun componibleMostrarHora() {
    var dataCreacio by remember {
        mutableStateOf(LocalDateTime.now())
    }

    var dataActual by
        mutableStateOf(LocalDateTime.now())


    val formatejadorData = DateTimeFormatter.ofPattern("HH:mm:ss-SS")

    Column {
        Text("Data creació: ${dataCreacio.format(formatejadorData)}")
        Text("Data actual: ${dataActual.format(formatejadorData)}")

        Button(
            onClick = {
                dataActual = LocalDateTime.now()
            }
        ) {
            Text("Actualitza")
        }
    }
}

@Composable
fun FormulariTemperatura() {

    var poblacio by remember { mutableStateOf("") }
    var temperatura by remember { mutableStateOf("0") }

    val errorTemperatura = temperatura.toIntOrNull() == null

    Column {
        Text(
            "Temperatura avui",
            style = MaterialTheme.typography.titleLarge.copy(
                color = Color(0xFFFF0000)
            )
        )

        Text("Entra la població")

        TextField(
            value = poblacio,
            onValueChange = { poblacio = it }
        )

        Text("Entra la temperatura")

        ComposableTermometreStateLess(
            temperatura = temperatura,
            onCanviar = { temperatura = it },
            errorTemperatura = errorTemperatura
        )

        Button(onClick = {
            if (!errorTemperatura && poblacio.length >= 1)
                Log.e("DEBUG", "Envio ${poblacio}, ${temperatura}")
            else
                Log.e("DEBUG","tens un error")
        }) { }
    }
}

@Composable
fun ComposableTermometreStateLess(
    temperatura: String,
    onCanviar: (String) -> Unit,
    errorTemperatura: Boolean
) {
    var idIcona = R.drawable.error

    if (!errorTemperatura) {
        val temperaturaInt = temperatura.toIntOrNull()
        if (temperaturaInt != null) {
            if (temperaturaInt >= 0)
                idIcona = R.drawable.sunny
            else
                idIcona = R.drawable.snow

        }
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .padding(10.dp)
            .border(
                width = 2.dp,
                color = if (errorTemperatura) Color.Red
                else Color.White
            )
    ) {
        TextField(
            value = temperatura,
            onValueChange = onCanviar
        )

        Icon(
            painter = painterResource(id = idIcona),
            contentDescription = "Termòmetre"
        )
    }
}

@Composable
fun ComposableTermometreStateFull() {
    val temperatura = remember { mutableStateOf("0") }
    val error = temperatura.value.toIntOrNull() == null
    var idIcona = if (temperatura.value.toInt() >= 0)
        R.drawable.sunny
    else if (temperatura.value.toInt() <= 0)
        R.drawable.snow
    else
        R.drawable.error

//    if (!error) {
//        if (temperatura.value.toInt() >= 0) {
//            R.drawable.sunny
//        }
//        else
//            R.drawable.snow
//    }

    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier
        .padding(10.dp)
        .border(width = 2.dp, color = if (error)
            Color.Red
        else
            Color.White
        )
    ) {
        TextField(value = temperatura.value,
            onValueChange = { temperatura.value = it }
        )
        Icon(painter = painterResource(idIcona), contentDescription = "")
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun preview() {

}
@Composable
fun altreExemple() {
    Box(Modifier.padding(top = 64.dp))

    val opcions = listOf<String>("Android", "Windows", "IOS", "Linux")
    val indexOpcioSeleccionada = remember { mutableStateOf(0) }

    SelectorHoritzontal(opcions = opcions, onOpcioSeleccionada = {indexOpcioSeleccionada.value = it}, indexOpcioSeleccionada = indexOpcioSeleccionada)
}

@Composable
fun SelectorHoritzontal(opcions: List<String>,
                        onOpcioSeleccionada : (Int) -> Unit,
                        indexOpcioSeleccionada: Int
                        ) {
    LazyRow() {
        itemsIndexed(opcions, itemContent = {index, opcio ->
            val colorFons = if (index == indexOpcioSeleccionada) Color(0xffff000)
            else
                Color(0xff00ff00)
            Text(
                text = opcio, Modifier.background(colorFons).clickable(enabled = true, onClick = {onOpcioSeleccionada(index)})
            )
        })
    }
}