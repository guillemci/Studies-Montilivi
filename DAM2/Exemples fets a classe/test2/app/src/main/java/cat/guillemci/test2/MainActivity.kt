package cat.guillemci.test2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.guillemci.test2.ui.theme.Test2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Test2Theme {
                ExempleScroll()
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Composable
fun Caixeta(modifier: Modifier, text: String = "") {
    Box(modifier = modifier
        .width(100.dp)
        .height(100.dp)
        ,content = {
            Text("hellos", modifier = Modifier.align(Alignment.Center))
        }
    )
}



@Composable
fun ExempleBox() {
    Box(
        modifier = Modifier.width(300.dp).height(300.dp).background(Color(0xFFFF0000)),
        content = {
            Caixeta(Modifier.align(Alignment.TopStart).background(Color(0xFF00FF00)),"text")
            Caixeta(Modifier.align(Alignment.Center).background(Color(0xFF00FF00)),"text")
        }
    )
}

@Composable
fun Formulari()
{
    var nom = remember() {mutableStateOf("")}
    var volsParticipar = remember() { mutableStateOf(false) }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("nom")
        TextField(
            value = nom.value,
            onValueChange = { text ->
                //Log.e("debug","repinto")
                nom.value = text
            }
        )
    }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(stringResource(R.string.participar))
        Checkbox(
            checked = volsParticipar.value,
            onCheckedChange = { check -> volsParticipar.value = check }
        )
    }
}

@Composable
fun ExempleScroll()
{
    val estatscroll = remember { ScrollState(0) }
    Column(Modifier
        .padding(16.dp)
        .verticalScroll(estatscroll)) {
        Text(ystringResource(R.string.lorem_ipsum)
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Test2Theme {
        Formulari()
    }
}