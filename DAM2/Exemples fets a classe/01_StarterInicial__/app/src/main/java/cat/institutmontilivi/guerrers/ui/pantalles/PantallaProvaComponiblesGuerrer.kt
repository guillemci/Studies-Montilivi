package cat.institutmontilivi.guerrers.ui.pantalles

import androidx.compose.foundation.layout.Column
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
import cat.institutmontilivi.guerrers.GuerrersApplication
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.model.Guerrer.Rang
import cat.institutmontilivi.guerrers.ui.comuns.CapsalerAambDetall
import cat.institutmontilivi.guerrers.ui.comuns.FilaDeValor
import cat.institutmontilivi.guerrers.ui.comuns.FilaInfo
import cat.institutmontilivi.guerrers.ui.comuns.ImatgeRodona
import cat.institutmontilivi.guerrers.ui.comuns.TitiolDeSeccio
import cat.institutmontilivi.guerrers.ui.comuns.iconaDe
import cat.institutmontilivi.guerrers.ui.comuns.textDe
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

@Preview(showBackground = true)
@Composable
fun PreviewPantallaProvaComponiblesGuerrer() {
    val guerrerDeProva = Guerrer(
        id = "1",
        nom = "Sauron",
        idClan = "clan1",
        foto = "https://exemple.cat/foto.png",
        color = "#6650A4",
        historia = "Un guerrer llegendari que va lluitar en mil batalles.",
        enMissio = false,
        forsa = 90,
        resistencia = 80,
        atac = 85,
        defensa = 70,
        vida = 100,
        agilitat = 60,
        experiencia = 10000,
        dataIncorporacio = "1240-03-15",
        reputacio = 95,
        rangMilitar = Rang.LLEGENDA
    )
    GuerrersTheme {
        ContingutGuerrer(guerrerDeProva)
    }
}

@Composable
fun PantallaProvaComponiblesGuerrer(modifier: Modifier = Modifier){
    val repositori = (LocalContext.current.applicationContext as GuerrersApplication).repositori

    var guerrer: Guerrer? by remember { mutableStateOf( null) }
    LaunchedEffect(Unit)
    {
        guerrer = repositori.guerrers().firstOrNull { it.rangMilitar == Rang.LLEGENDA }
    }
    if (guerrer == null){
        Text("Carregant...", modifier = modifier)
    }else{
        val g = guerrer as Guerrer
        ContingutGuerrer(g, modifier)
    }
}

@Composable
fun ContingutGuerrer(g: Guerrer, modifier: Modifier = Modifier)
{
    Column(modifier = modifier)
    {
        CapsalerAambDetall(
            titol = g.nom,
            subtitol = g.historia,
            slotImatge = {ImatgeRodona(g.foto, "Foto guerrer")}
        )

        TitiolDeSeccio("Dades personals")
        FilaInfo("nom:", g.nom)
        FilaInfo("Historia", g.historia)
        FilaInfo("Data incorporacio", g.dataIncorporacio)
        TitiolDeSeccio("Rang")
        FilaDeValor(iconaDe(g.rangMilitar), textDe(g.rangMilitar))
    }
}