package cat.institutmontilivi.guerrers.ui.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Guerrer.Rang
import cat.institutmontilivi.guerrers.ui.comuns.FilaDeValor
import cat.institutmontilivi.guerrers.ui.comuns.FilaInfo
import cat.institutmontilivi.guerrers.ui.comuns.TitiolDeSeccio
import cat.institutmontilivi.guerrers.ui.comuns.iconaDe
import cat.institutmontilivi.guerrers.ui.comuns.textDe
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

@Preview
@Composable
fun PantallaProvaComponibles(
    modifier: Modifier = Modifier
){
    val  rang = Rang.OFICIAL
    GuerrersTheme {
        Column(modifier = modifier
            .background(color = MaterialTheme.colorScheme.primaryContainer))
        {
            TitiolDeSeccio("Dades Guerrer")
            FilaInfo("nom", "Sauron")
            FilaInfo("Força", valor = "90")
            FilaDeValor(
                icona = R.drawable.rang_novell,
                text = R.string.rang_novell,
            )
            FilaDeValor(icona = iconaDe(rang),
                text = textDe(rang))
        }
    }
}
