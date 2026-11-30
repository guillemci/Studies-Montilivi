package com.guillemci.datafakerdadescarregades.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

fun colorDesDeHex(codiColor : String) = Color(android.graphics.Color.parseColor(codiColor))

fun colorDeTextSobre(color: Color) : Color {
    var colorRetornar = Color.Black

    if (color.luminance() < 0.5)
        colorRetornar = Color.White

    return colorRetornar
}

@Composable
fun TitiolDeSeccio(
    titol: String,
    modifier: Modifier = Modifier,
    colorText: Color = MaterialTheme.colorScheme.primary
) {
    Text(
        text = titol,
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        color = colorText
    )
}

@Composable
fun FilaInfo(
    etiqueta: String,
    valor: String,
    modifier: Modifier = Modifier,
    colorText: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = etiqueta,
            style = MaterialTheme.typography.bodyMedium,
            color = colorText
        )

        Text(
            text = valor,
            modifier = Modifier.weight(1f).padding(start = 16.dp),
            textAlign = TextAlign.End,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = colorText
        )
    }
}

@Composable
fun FilaDeValor(
    @DrawableRes icona: Int,
    @StringRes text: Int,
    modifier: Modifier = Modifier,
    colorIcona: Color = MaterialTheme.colorScheme.primary,
    colorText: Color = MaterialTheme.colorScheme.onSurface
){
    Row(modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    )
    {
        Icon(
            painter = painterResource(icona),
            contentDescription = null,
            tint = colorIcona
        )
        Text(
            text = stringResource(text),
            color = colorText
        )
    }
}