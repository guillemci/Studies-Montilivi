package com.guillemci.datafakerdadescarregades.comuns

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Person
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
import coil3.compose.AsyncImage

@Preview
@Composable
fun PreviewImatge() {

    CapsalerAambDetall(titol = "titol ig", subtitol = "subtitol igno") {
        ImatgeRodona(url = "https://robohash.org/xstnaqfh.png", descripcio = "chi", esUnProjecteImportant = true)
    }


}

@Composable
fun ImatgeRodona(url: String,
                 descripcio: String,
                 iconaDeError: ImageVector = Icons.Default.Android,
                 modifier: Modifier = Modifier.size(80.dp),
                 esUnProjecteImportant : Boolean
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
                       colorDeFons: Color = MaterialTheme.colorScheme.tertiaryContainer,
                       modifier: Modifier = Modifier,
                       slotImatge: @Composable ()-> Unit,
){
    Row(modifier.background(colorDeFons), verticalAlignment = Alignment.CenterVertically)
    {
        slotImatge()
        Column(Modifier.weight(1f).padding(16.dp))
        {
            Text(titol, style = MaterialTheme.typography.headlineSmall)
            Text(subtitol, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}
