package cat.institutmontilivi.guerrers
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GuerrersTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComprovacioDeDades(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

data class Linia (val nivell:Int, val text: String)
@Composable
fun ComprovacioDeDades (modifier:Modifier = Modifier)
{
    val repositori = (LocalContext.current.applicationContext as GuerrersApplication).repositori;

    var linies by remember { mutableStateOf<List<Linia>>(emptyList()) }

    LaunchedEffect(Unit) {
        val resultat = mutableListOf<Linia>()
        for (territori in repositori.territoris()) {
            resultat.add(Linia(0, "${territori.nom} (${territori.tipus}, ${territori.clima})"))
            for (clan in repositori.clansDelTerritori(territori.id)) {
                val membres = repositori.guerrersDelClan(clan.id)
                resultat.add(Linia(1, "${clan.nom} (${membres.size} membres)"))
                for (guerrer in membres) {
                    val lider = if (guerrer.id == clan.idLider) " · LÍDER" else ""
                    resultat.add(Linia(2, "${guerrer.nom} · ${guerrer.rangMilitar}$lider"))
                }
            }
        }
        linies = resultat
    }

    if (linies.isEmpty()) {
        Text(text = "Carregant les dades...", modifier = modifier.padding(16.dp))
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(linies) { linia ->
                val estil = when (linia.nivell) {
                    0 -> MaterialTheme.typography.titleLarge
                    1 -> MaterialTheme.typography.titleMedium
                    else -> MaterialTheme.typography.bodyMedium
                }
                Text(
                    text = linia.text,
                    style = estil,
                    modifier = Modifier.padding(start = (linia.nivell * 24).dp, top = 2.dp)
                )
            }
        }
    }
}