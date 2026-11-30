package cat.institutmontilivi.guerrers.ui.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Guerrer
import coil3.compose.AsyncImage

@Composable
fun ImatgeRodona(url: String,
                 descripcio: String,
                 iconaDeError: ImageVector = Icons.Default.Person,
                 modifier: Modifier = Modifier.size(80.dp))
{
    AsyncImage(
        model = url,
        contentDescription = descripcio,
        error = rememberVectorPainter(iconaDeError),
        modifier = modifier.clip(shape = CircleShape),
        contentScale = ContentScale.Crop
    )
}
@Composable
fun CapsalerAambDetall(titol: String,
                       subtitol: String,
                       colorDeFons: Color = MaterialTheme.colorScheme.tertiaryContainer,
                       slotImatge: @Composable ()-> Unit,
                       modifier: Modifier = Modifier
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
