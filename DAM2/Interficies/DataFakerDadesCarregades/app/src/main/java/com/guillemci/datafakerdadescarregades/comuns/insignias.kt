package com.guillemci.datafakerdadescarregades.comuns

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.dades.DadesDeMostra

val FormaHexagon = GenericShape { mida, _ ->
    moveTo(mida.width * 0.5f, 0f)                  // punta de dalt
    lineTo(mida.width, mida.height * 0.25f)
    lineTo(mida.width, mida.height * 0.75f)
    lineTo(mida.width * 0.5f, mida.height)         // punta de baix
    lineTo(0f, mida.height * 0.75f)
    lineTo(0f, mida.height * 0.25f)
    close()                                        // torna al primer punt
}

val FormaPeno = GenericShape { mida, _ ->
    moveTo(0f, 0f)
    lineTo(mida.width, 0f)
    lineTo(mida.width, mida.height)
    lineTo(mida.width * 0.5f, mida.height * 0.8f)  // el fons de l'osca
    lineTo(0f, mida.height)
    close()
}

val FormaOctagon = GenericShape { mida, _ ->
    moveTo(mida.width * 0.3f, 0f)
    lineTo(mida.width * 0.7f, 0f)
    lineTo(mida.width, mida.height * 0.3f)
    lineTo(mida.width, mida.height * 0.7f)
    lineTo(mida.width * 0.7f, mida.height)
    lineTo(mida.width * 0.3f, mida.height)
    lineTo(0f, mida.height * 0.7f)
    lineTo(0f, mida.height * 0.3f)
    close()
}

val FormaBala = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 16.dp, bottomEnd = 16.dp)

val FormaTallada = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)

val FormaEstrellaPrima = GenericShape { mida, _ ->
    moveTo(mida.width * 0.5f, 0f)
    lineTo(mida.width * 0.6f, mida.height * 0.4f)
    lineTo(mida.width, mida.height * 0.4f)
    lineTo(mida.width * 0.7f, mida.height * 0.6f)
    lineTo(mida.width * 0.8f, mida.height)
    lineTo(mida.width * 0.5f, mida.height * 0.8f)
    lineTo(mida.width * 0.2f, mida.height)
    lineTo(mida.width * 0.3f, mida.height * 0.6f)
    lineTo(0f, mida.height * 0.4f)
    lineTo(mida.width * 0.4f, mida.height * 0.4f)
    lineTo(mida.width * 0.5f, 0f)
    close()
}


@Preview
@Composable
fun PreviewFormas() {
    val formes = listOf(
        FormaHexagon,
        FormaPeno,
        FormaEstrellaPrima,
        //FormaBala
        FormaOctagon
    )

    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        formes.forEach { forma ->
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(forma)
                    .background(Color.Blue)
                    .border(3.dp, Color.Black, forma)
            )
        }
    }
}



@Preview
@Composable
fun PreviewInsignias() {
    Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        InsigniaRodona(icona = painterResource(iconaDe(genere = Joc.Genere.SUPERVIVENCIA)), descripcio = "Genere supervivencia", modifier = Modifier.size(32.dp))
        InsigniaHexagonal(icona = painterResource(iconaDe(genere = Joc.Genere.ESTRATEGIA)), descripcio = "Genere estrategia")
        InsigniaAnell(icona = painterResource(iconaDe(genere = Joc.Genere.SIMULACIO)), descripcio = "Genere simulacio", modifier = Modifier.size(80.dp))
        InsigneaCustom(icona = painterResource(iconaDe(Empresa.TipusEmpresa.EMPRESA_TECNOLOGICA)), descripcio = "Genere simulacio", modifier = Modifier.size(80.dp))
    }
}

@Composable
fun InsigniaRodona(
    icona: Painter,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.primaryContainer,
    colorIcona: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(colorFons),
        contentAlignment = Alignment.Center
    ) {
        Icon(icona, contentDescription = descripcio, tint = colorIcona, modifier = Modifier.fillMaxSize(0.6f))
    }
}

//@Composable
//fun InsigneaCustom(
//    icona: Painter,
//    modifier: Modifier = Modifier,
//    descripcio: String? = null,
//    colorFons: Color = MaterialTheme.colorScheme.primaryContainer,
//    colorVora: Color = MaterialTheme.colorScheme.secondary,
//    colorIcona: Color = MaterialTheme.colorScheme.onPrimaryContainer,
//) {
//    Box(
//        modifier = modifier
//            .size(64.dp)
//            .clip(FormaEstrellaPrima)
//            .background(colorFons)
//            .border(2.dp, colorVora, FormaEstrellaPrima),
//        contentAlignment = Alignment.Center
//    ) {
//        Icon(
//            painter = icona,
//            contentDescription = descripcio,
//            tint = colorIcona,
//            modifier = Modifier
//                .size(24.dp)
//                .offset(y = 7.dp)
//        )
//    }
//}


@Composable
fun InsigneaCustom(
    icona: Painter,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.primaryContainer,
    colorVora: Color = MaterialTheme.colorScheme.secondary,
    colorIcona: Color = MaterialTheme.colorScheme.onPrimaryContainer,
) {
    BoxWithConstraints(
        modifier = modifier
            .size(64.dp)
            .clip(FormaEstrellaPrima)
            .background(colorFons)
            .border(2.dp, colorVora, FormaEstrellaPrima),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = icona,
            contentDescription = descripcio,
            tint = colorIcona,
            modifier = Modifier
                .size(minOf(maxWidth, maxHeight) * 0.35f)
                .offset(y = maxHeight * 0.08f)
        )
    }
}



@Composable
fun InsigniaHexagonal(
    icona: Painter,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.secondaryContainer,
    colorVora: Color = MaterialTheme.colorScheme.secondary,
    colorIcona: Color = MaterialTheme.colorScheme.onSecondaryContainer,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(FormaHexagon)
            .background(colorFons)
            .border(2.dp, colorVora, FormaHexagon),
        contentAlignment = Alignment.Center
    ) {
        Icon(icona, contentDescription = descripcio, tint = colorIcona, modifier = Modifier.fillMaxSize(0.5f))
    }
}

@Composable
fun InsigniaAnell(
    icona: Painter,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorAnell: Color = MaterialTheme.colorScheme.tertiary,
    colorFons: Color = MaterialTheme.colorScheme.tertiaryContainer,
    colorIcona: Color = MaterialTheme.colorScheme.onTertiaryContainer,
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .border(4.dp, colorAnell, CircleShape)
            .padding(7.dp)
            .background(colorFons, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(icona, contentDescription = descripcio, tint = colorIcona, modifier = Modifier.fillMaxSize(0.6f))
    }
}

@Composable
fun InsigniaOctagonal(
    icona: Painter? = null,
    text: String? = null,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.primary,
    colorContingut: Color = MaterialTheme.colorScheme.onPrimary,
) {
    Surface(
        modifier = modifier,
        shape = FormaOctagon,
        color = colorFons,
        contentColor = colorContingut
    ) {
        Row(
            modifier = Modifier.padding(
                start = 12.dp,
                end = 12.dp,
                top = 4.dp,
                bottom = 4.dp
            ),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icona != null) {
                Icon(
                    icona,
                    contentDescription = descripcio,
                    modifier = Modifier.size(18.dp)
                )
            }

            if (icona != null && text != null) {
                Spacer(Modifier.width(6.dp))
            }

            if (text != null) {
                Text(text, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

@Composable
fun InsigniaBala(
    icona: Painter? = null,
    text: String? = null,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.primary,
    colorContingut: Color = MaterialTheme.colorScheme.onPrimary,
) {
    Surface(
        modifier = modifier,
        shape = FormaBala,
        color = colorFons,
        contentColor = colorContingut
    ) {
        Row(
            modifier = Modifier.padding(start = 8.dp, end = 12.dp, top = 4.dp, bottom = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icona != null) {
                Icon(icona, contentDescription = descripcio, modifier = Modifier.size(18.dp))
            }
            if (icona != null && text != null) {
                Spacer(Modifier.width(6.dp))
            }
            if (text != null) {
                Text(text, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}



@Composable
fun InsigniaTallada(
    icona: Painter? = null,
    text: String? = null,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.secondaryContainer,
    colorContingut: Color = MaterialTheme.colorScheme.onSecondaryContainer,
) {
    Surface(
        modifier = modifier,
        shape = FormaTallada,
        color = colorFons,
        contentColor = colorContingut,
        border = BorderStroke(1.dp, colorContingut)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icona != null) {
                Icon(icona, contentDescription = descripcio, modifier = Modifier.size(16.dp))
            }
            if (icona != null && text != null) {
                Spacer(Modifier.width(6.dp))
            }
            if (text != null) {
                Text(text.uppercase(), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
@Preview
fun InsigneaPreview() {
    Column(modifier = Modifier.padding(20.dp)) {
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigniaBala(icona = painterResource(iconaDe(Joc.Genere.MUSICAL)))
            InsigniaBala(text = stringResource(textDe(Joc.Genere.MUSICAL)))
            InsigniaBala(text = stringResource(textDe(Joc.Genere.MUSICAL)), icona = painterResource(iconaDe(Joc.Genere.MUSICAL)))
        }
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigniaTallada(icona = painterResource(iconaDe(Joc.Genere.MUSICAL)))
            InsigniaTallada(text = stringResource(textDe(Joc.Genere.MUSICAL)))
            InsigniaTallada(text = stringResource(textDe(Joc.Genere.MUSICAL)), icona = painterResource(iconaDe(Joc.Genere.MUSICAL)))
        }
    }
}

@Composable
fun InsigniaPeno(
    icona: Painter? = null,
    text: String? = null,
    modifier: Modifier = Modifier,
    descripcio: String? = null,
    colorFons: Color = MaterialTheme.colorScheme.tertiary,
    colorContingut: Color = MaterialTheme.colorScheme.onTertiary,
) {
    Surface(
        modifier = modifier.size(width = 72.dp, height = 84.dp),
        shape = FormaPeno,
        color = colorFons,
        contentColor = colorContingut
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(1f))
            if (icona != null) {
                Icon(
                    icona,
                    contentDescription = descripcio,
                    modifier = Modifier
                        .weight(4f)
                        .aspectRatio(1f)
                )
            }
            if (text != null) {
                Text(
                    text,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.weight(3f))
        }
    }
}

@Composable
@Preview
fun InsigneaPenoPreview() {
    Column(modifier = Modifier.padding(20.dp)) {
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigniaPeno(icona = painterResource(iconaDe(Joc.Genere.ACCIO)), modifier = Modifier.size(36.dp, 42.dp))
            InsigniaPeno(text = stringResource(textDe(Joc.Genere.ACCIO)))
            InsigniaPeno(text = stringResource(textDe(Joc.Genere.ACCIO)), icona = painterResource(iconaDe(Joc.Genere.ACCIO)), modifier = Modifier.size(120.dp, 140.dp))
        }
    }
}

@Composable
fun <T> ContenidorFlux(
    valors: List<T>,
    modifier: Modifier = Modifier,
    insignia: @Composable (T) -> Unit,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (valor in valors) {
            insignia(valor)
        }
    }
}

@Composable
fun <T> ContenidorSuperposat(
    valors: List<T>,
    modifier: Modifier = Modifier,
    maxim: Int = 4,
    mida: Dp = 40.dp,
    forma: Shape = CircleShape,
    colorVora: Color = MaterialTheme.colorScheme.surface,
    insignia: @Composable (T) -> Unit,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy((-24).dp)
    ) {
        for (valor in valors.take(maxim)) {
            Box(
                modifier = Modifier
                    .size(mida)
                    .clip(forma)
                    .background(colorVora)
                    .padding(2.dp),
                contentAlignment = Alignment.Center
            ) {
                insignia(valor)
            }
        }
        val queden = valors.size - maxim
        if (queden > 0) {
            Box(
                modifier = Modifier
                    .size(mida)
                    .clip(forma)
                    .background(colorVora)
                    .padding(2.dp)
                    .clip(forma)
                    .background(MaterialTheme.colorScheme.secondaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+$queden",
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun <T> ContenidorColleccio(
    tots: List<T>,
    triats: List<T>,
    modifier: Modifier = Modifier,
    insignia: @Composable (T) -> Unit,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (valor in tots) {
            val elTe = valor in triats
            Box(modifier = Modifier.alpha(if (elTe) 1f else 0.25f)) {
                insignia(valor)
            }
        }
    }
}



@Composable
fun <T> ContenidorLliscant(
    valors: List<T>,
    modifier: Modifier = Modifier,
    insignia: @Composable (T) -> Unit,
) {
    Row(
        modifier = modifier.horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (valor in valors) {
            insignia(valor)
        }
    }
}


@Preview(showBackground = true, widthDp = 360)
@Composable
private fun ContenidorsPreview() {

    val joc = DadesDeMostra.jocs[0]

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TitolDeSeccio("Flux: gèneres")
        ContenidorFlux(Joc.Genere.entries) { genere ->
            InsigniaTallada(
                painterResource(iconaDe(genere)),
                stringResource(textDe(genere))
            )
        }

        TitolDeSeccio("Superposat: gèneres")
        ContenidorSuperposat(Empresa.EstatEmpresa.entries) { genere ->
            InsigniaRodona(painterResource(iconaDe(genere)))
        }

        TitolDeSeccio("Col·lecció: gèneres")
        ContenidorColleccio(
            Joc.Genere.entries,
            joc.generesJoc
        ) { genere ->
            InsigniaHexagonal(painterResource(iconaDe(genere)))
        }

        TitolDeSeccio("Lliscant: especialitats")
        ContenidorLliscant(Equip.Especialitat.entries) { especialitat ->
            InsigniaBala(
                painterResource(iconaDe(especialitat)),
                stringResource(textDe(especialitat))
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun prova() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TitolDeSeccio("Tema color cla")
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigneaCustom(icona = painterResource(iconaDe(Joc.Genere.AVENTURA)), modifier = Modifier.size(30.dp))
            InsigneaCustom(icona = painterResource(iconaDe(Joc.Genere.AVENTURA)))
            InsigneaCustom(icona = painterResource(iconaDe(Joc.Genere.AVENTURA)), modifier = Modifier.size(128.dp))
        }
        TitolDeSeccio("Tema color fosc")
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigneaCustom(icona = painterResource(iconaDe(Joc.Genere.AVENTURA)), modifier = Modifier.size(30.dp),
                colorFons = MaterialTheme.colorScheme.surfaceContainerHighest,
                colorVora = MaterialTheme.colorScheme.outline,
                colorIcona = MaterialTheme.colorScheme.onSurface
            )

            InsigneaCustom(
                icona = painterResource(iconaDe(Joc.Genere.AVENTURA)),
                colorFons = MaterialTheme.colorScheme.surfaceContainerHighest,
                colorVora = MaterialTheme.colorScheme.outline,
                colorIcona = MaterialTheme.colorScheme.onSurface
            )

            InsigneaCustom(
                icona = painterResource(iconaDe(Joc.Genere.AVENTURA)),
                modifier = Modifier.size(128.dp),
                colorFons = MaterialTheme.colorScheme.surfaceContainerHighest,
                colorVora = MaterialTheme.colorScheme.outline,
                colorIcona = MaterialTheme.colorScheme.onSurface
            )
        }
        TitolDeSeccio("Superposat: gèneres")
        ContenidorSuperposat(Empresa.EstatEmpresa.entries, forma = FormaEstrellaPrima) { genere ->
            InsigneaCustom(painterResource(iconaDe(genere)), )
        }
    }
}

@Composable
@Preview
fun InsigneaOctagonPreview() {
    Column(modifier = Modifier.padding(20.dp)) {
        Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            InsigniaOctagonal(icona = painterResource(iconaDe(Joc.Genere.ACCIO)))
            InsigniaOctagonal(text = stringResource(textDe(Joc.Genere.ACCIO)))
            InsigniaOctagonal(text = stringResource(textDe(Joc.Genere.ACCIO)), icona = painterResource(iconaDe(Joc.Genere.ACCIO)))
        }
    }
}

@Composable
fun <T> ContenidorColleccioDiagonal(
    tots: List<T>,
    triats: List<T>,
    modifier: Modifier = Modifier,
    insignia: @Composable (T) -> Unit,
) {
    Column(modifier = modifier) {
        tots.forEachIndexed { index, valor ->
            val elTe = valor in triats

            Box(
                modifier = Modifier
                    .padding(start = (index * 8).dp)
                    .alpha(if (elTe) 1f else 0.25f)
            ) {
                insignia(valor)
            }
        }
    }
}


