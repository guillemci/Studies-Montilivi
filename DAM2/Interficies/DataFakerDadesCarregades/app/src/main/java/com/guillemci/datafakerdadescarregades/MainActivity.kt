package com.guillemci.datafakerdadescarregades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Euro
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.guillemci.datafakerdadescarregades.ui.theme.DataFakerDadesCarregadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DataFakerDadesCarregadesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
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
    Prova()

}

fun Fitxer() {
    R.raw.conjuntDadesFaker
}

@Composable
fun Prova() {
    Icon(
        imageVector = Icons.Filled.Euro,
        contentDescription = "Euro"
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DataFakerDadesCarregadesTheme {
        Greeting("Android")
    }
}