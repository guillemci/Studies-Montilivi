package cat.institutmontilivi.guerrers

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuerrersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComprovacioDeDades(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

data class Linea (val nivell: Int, val text : String)
@Composable
fun ComprovacioDeDades(modifier: Modifier = Modifier) {
    val repositori = (LocalContext.current.applicationContext as GuerrersApplication).repositori

    val lines by remember { mutableStateOf<List<Linea>>(emptyList()) }


}
