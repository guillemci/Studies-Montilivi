package com.guillemci.datafakerdadescarregades.comuns

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import coil3.compose.AsyncImage
import com.guillemci.datafakerdadescarregades.dades.DadesDeMostra

@Preview
@Composable
fun PreviewCapcaleraJoc() {
    PreviewCapcaleraInmersio(DadesDeMostra.jocs, DadesDeMostra.equips, DadesDeMostra.empreses)
}

@Composable
fun PreviewCapcaleraInmersio(jocs : List<Joc>, equips : List<Equip>, empresa : List<Empresa>) {
    Column() {
        jocs.forEach { joc ->

            var eq = equips.firstOrNull { equip -> equip.idEquip == joc.equip  }

            val subtitol = if (joc.lore.isNotBlank()) {
                "${joc.lore} · ${eq?.nomEquip ?: "Nom d'equip no registrat"}"
            } else {
                eq?.nomEquip ?: "Nom d'equip no registrat"
            }

            CapsalerAambDetall(titol = joc.nom, subtitol = subtitol, slotImatge = { ImatgeRodona(joc.imatge, "imatge de $joc.nom", esUnProjecteImportant = joc.esUnProjecteImportant) }, colorDeFons = colorDesDeHex(joc.colorFons))
        }
    }
}

@Composable
fun ImatgeRodona(
    url: String,
    descripcio: String,
    esUnProjecteImportant : Boolean,
    iconaDeError: ImageVector = Icons.Default.Android,
    modifier: Modifier = Modifier.size(80.dp),
)
{
    Box() {
        AsyncImage(
            model = url,
            contentDescription = descripcio,
            error = rememberVectorPainter(iconaDeError),
            modifier = modifier.clip(shape = CircleShape).align(Alignment.Center),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .size(28.dp)
                .background(MaterialTheme.colorScheme.background, CircleShape) // "vora" del color del fons
                .padding(4.dp)
                .background(if (esUnProjecteImportant) Color.Yellow else Color.White, CircleShape) // verd de Discord
        )
    }
}

@Composable
fun CapsalerAambDetall(titol: String,
                       subtitol: String,
                       slotImatge: @Composable ()-> Unit,
                       modifier: Modifier = Modifier,
                       colorDeFons: Color = MaterialTheme.colorScheme.tertiaryContainer,
){
    Row(modifier.background(colorDeFons), verticalAlignment = Alignment.CenterVertically)
    {
        slotImatge()
        Column(Modifier.weight(1f).padding(16.dp))
        {
            Text(text = titol, style = MaterialTheme.typography.headlineSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(text = subtitol, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}
