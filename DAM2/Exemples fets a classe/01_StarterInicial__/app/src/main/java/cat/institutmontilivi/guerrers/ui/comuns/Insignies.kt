//import androidx.compose.foundation.background
//import androidx.compose.foundation.border
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.shape.GenericShape
//import androidx.compose.material3.Icon
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Surface
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.painter.Painter
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import cat.institutmontilivi.dades.DadesDeMostra
//import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme
//
//val FormaHexagonal = GenericShape { mida, _ ->
//    moveTo(mida.width * 0.25f, 0f)
//    lineTo(mida.width * 0.75f, 0f)
//    lineTo(mida.width, mida.height * 0.25f)
//    lineTo(mida.width, mida.height * 0.75f)
//    lineTo(mida.width * 0.75f, mida.height)
//    lineTo(mida.width * 0.25f, mida.height)
//    lineTo(0f, mida.height * 0.75f)
//    lineTo(0f, mida.height * 0.25f)
//    close()
//}
//
//val FormaPeno = GenericShape { mida, _ ->
//    moveTo(0f, 0f)
//    lineTo(mida.width, 0f)
//    lineTo(mida.width, mida.height)
//    lineTo(mida.width * 0.5f, mida.height * 0.8f)  // el fons de l'osca
//    lineTo(0f, mida.height)
//    close()
//}
//
//@Composable
//fun InsigniaHexagonal(
//    icona: Painter,
//    modifier: Modifier = Modifier,
//    descripcio: String? = null,
//    colorFons: Color = MaterialTheme.colorScheme.secondaryContainer,
//    colorVora: Color = MaterialTheme.colorScheme.secondary,
//    colorIcona: Color = MaterialTheme.colorScheme.onSecondaryContainer
//) {
//    Box(
//        modifier = modifier
//            .size(48.dp)
//            .clip(FormaHexagonal)
//            .background(colorFons)
//            .border(2.dp, colorVora, FormaHexagonal),
//        contentAlignment = Alignment.Center
//    ) {
//        Icon(
//            painter = icona,
//            contentDescription = descripcio,
//            tint = colorIcona
//        )
//    }
//}
//
//@Composable
//fun InsigniaPeno(
//    icona: Painter?,
//    text : String?,
//    modifier: Modifier = Modifier,
//    descripcio: String? = null,
//    colorFons: Color = MaterialTheme.colorScheme.secondaryContainer,
//    colorVora: Color = MaterialTheme.colorScheme.secondary,
//    colorIcona: Color = MaterialTheme.colorScheme.onSecondaryContainer
//) {
//    Surface(
//        modifier = Modifier
//            .padding(horizontal = 4.dp).size(48.dp),
//        shape = FormaPeno,
//        color = colorFons,
//        contentColor = colorIcona
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            if (icona != null) {
//                Icon(icona, descripcio,
//                    modifier = modifier.weight(1f)
//                )
//            }
//            if (text != null) {
//                Text(
//                    text,
//                    style = MaterialTheme.typography.labelSmall,
//                    fontWeight = FontWeight.Bold,
//                    maxLines = 1,
//                    overflow = TextOverflow.Ellipsis
//                    )
//            }
//            Spacer(modifier = Modifier.weight(1f))
//        }
//    }
//}
//
//
//
//@Preview
//@Composable
//fun PreviewInsignies() {
//    val guerrer = DadesDeMostra.llegenda
//    val rang = guerrer.rangMilitar
//
//    GuerrersTheme {c
//        Column() {
//            InsigniaHexagonal(
//                painterResource(cat.institutmontilivi.guerrers.R.drawable.rang_llegenda)
//            )
//            InsigniaPeno(
//                painterResource(cat.institutmontilivi.guerrers.R.drawable.rang_llegenda), stringResource(cat.institutmontilivi.guerrers.R.string.rang_llegenda)
//            )
//        }
//    }
//}

package cat.institutmontilivi.guerrers.ui.comuns

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.institutmontilivi.dades.DadesDeMostra
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

// Insígnies: una icona (i, en algunes, un text) dins d'una forma.
// Totes segueixen el mateix patró:
//  - La icona és un Painter: pot venir dels recursos (painterResource) o de Material
//    (rememberVectorPainter(Icons.Default.Check)).
//  - El text arriba ja escrit (per exemple, amb stringResource): la insígnia no sap res dels enums.
//  - Els colors són paràmetres opcionals amb el valor per defecte del tema.
//  - La mida per defecte va després del modifier: si qui la crida hi posa una altra mida, mana la seva.
//  - A les insígnies només d'icona, la icona ocupa una part de la insígnia (fillMaxSize(0.6f) és
//    el 60 %), no una mida fixa. Així, si la insígnia es fa més gran o més petita, la icona també.

// region Formes pròpies
// Una GenericShape és un camí (Path) que es dibuixa dins de la mida del componible.
// (0, 0) és la cantonada de dalt a l'esquerra; (mida.width, mida.height), la de baix a la dreta.
// Les coordenades es donen com a fracció de la mida, perquè la forma serveixi per a qualsevol mida.

/** Hexàgon amb una punta a dalt i una a baix. */
val FormaHexagon = GenericShape { mida, _ ->
    moveTo(mida.width * 0.5f, 0f)                  // punta de dalt
    lineTo(mida.width, mida.height * 0.25f)
    lineTo(mida.width, mida.height * 0.75f)
    lineTo(mida.width * 0.5f, mida.height)         // punta de baix
    lineTo(0f, mida.height * 0.75f)
    lineTo(0f, mida.height * 0.25f)
    close()                                        // torna al primer punt
}

/** Penó: un rectangle amb una osca en forma de V a baix. */
val FormaPeno = GenericShape { mida, _ ->
    moveTo(0f, 0f)
    lineTo(mida.width, 0f)
    lineTo(mida.width, mida.height)
    lineTo(mida.width * 0.5f, mida.height * 0.8f)  // el fons de l'osca
    lineTo(0f, mida.height)
    close()
}

// Formes fetes amb les de Compose: només canvien les mides de les cantonades.

/** Les cantonades de la dreta, més rodones que les de l'esquerra. */
val FormaBala = RoundedCornerShape(topStart = 4.dp, bottomStart = 4.dp, topEnd = 16.dp, bottomEnd = 16.dp)

/** Dues cantonades tallades en diagonal: la de dalt a l'esquerra i la de baix a la dreta. */
val FormaTallada = CutCornerShape(topStart = 8.dp, bottomEnd = 8.dp)

// endregion

// region Insígnies només amb icona

/** Icona dins d'un cercle. [CircleShape] és una de les formes que ja porta Compose. */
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

/**
 * Icona dins d'un hexàgon amb vora. Fa servir la forma pròpia [FormaHexagon] tres cops:
 * per retallar, per al fons i per a la vora.
 */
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

/**
 * Icona dins d'un cercle envoltat d'un anell gruixut.
 * L'ordre dels modificadors fa el dibuix: primer la vora (l'anell), després un marge,
 * i el fons es pinta dins del marge. Per això queda un espai entre l'anell i el fons.
 */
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

// endregion

// region Insígnies amb icona i text
// Fan servir una Surface. El seu contentColor és el color per defecte de tot el que hi ha a dins:
// la Icon i el Text l'agafen sols, sense posar-los cap color.
//
// La icona i el text són opcionals (Painter? i String?, amb null per defecte): es dibuixa només el
// que no és null. Es poden fer servir així:
//     InsigniaBala(icona, text)          // totes dues coses
//     InsigniaBala(text = "Llegenda")    // només el text
//     InsigniaBala(icona = icona)        // només la icona
// Quan només hi ha icona, [descripcio] és el que llegeix el lector de pantalla.

/** Icona i text en fila, amb la forma [FormaBala]. */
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
                Spacer(Modifier.width(6.dp))  // l'espai només fa falta si hi ha totes dues coses
            }
            if (text != null) {
                Text(text, style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

/** Icona i text en fila, amb la forma [FormaTallada] (feta amb [CutCornerShape]) i una vora fina. */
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

/**
 * Penó vertical amb la icona a dalt i el text a sota. Per defecte fa 72 × 84 dp, però s'adapta a la
 * mida que li arribi pel modifier: l'alçada es reparteix amb pesos (weight), no amb dp fixos.
 *  - Spacer de pes 1: el marge de dalt.
 *  - Icona de pes 4: ocupa l'espai que li toca, i aspectRatio(1f) la fa quadrada.
 *  - El text: l'alçada d'una línia. Si és massa llarg, s'acaba amb "…".
 *  - Spacer de pes 3: el marge de baix, perquè res no caigui dins de l'osca.
 * Weight reparteix l'espai que queda després de col·locar els elements sense pes (aquí, el text):
 * la icona se n'emporta 4 parts de 8, el marge de dalt 1 i el de baix 3.
 * El text no canvia de mida: en un penó molt petit, millor posar-hi només la icona.
 */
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

// endregion

// region Exemple avançat
// Aquesta insígnia és per mirar-la, no per saber-la fer: ensenya fins on es pot arribar.
// Té quatre capes, una sobre l'altra dins d'un Box:
//  1. un sol de rajos dibuixat a mà (drawBehind),
//  2. un escut amb un degradat i una doble vora (una de sòlida i una de discontínua),
//  3. tres estrelles i la icona,
//  4. una cinta amb el text i les puntes en cua d'oreneta.
// Per defecte fa 200 dp, però s'adapta a la mida del modifier: InsigniaDeLlegenda(..., Modifier.size(120.dp)).

/** Escut heràldic: recte a dalt i acabat en punta a baix, amb els costats corbats. */
val FormaEscut = GenericShape { mida, _ ->
    moveTo(0f, 0f)
    lineTo(mida.width, 0f)
    lineTo(mida.width, mida.height * 0.55f)
    // quadraticTo(punt de control, punt final): la línia es corba cap al punt de control.
    quadraticTo(mida.width, mida.height * 0.85f, mida.width * 0.5f, mida.height)
    quadraticTo(0f, mida.height * 0.85f, 0f, mida.height * 0.55f)
    close()
}

/** Cinta amb un tall en forma de V a cada punta (cua d'oreneta). */
val FormaCinta = GenericShape { mida, _ ->
    val osca = mida.height * 0.5f
    moveTo(0f, 0f)
    lineTo(mida.width, 0f)
    lineTo(mida.width - osca, mida.height * 0.5f)
    lineTo(mida.width, mida.height)
    lineTo(0f, mida.height)
    lineTo(osca, mida.height * 0.5f)
    close()
}

@Composable
fun InsigniaDeLlegenda(
    icona: Painter,
    text: String,
    modifier: Modifier = Modifier,
    colorBase: Color = MaterialTheme.colorScheme.primary,
    colorDaurat: Color = Color.Yellow,
) {
    // lerp barreja dos colors: amb 0.5f, meitat i meitat. Així en surt una versió més fosca.
    val colorBaseFosc = lerp(colorBase, Color.Black, 0.5f)
    val colorSobreBase = colorDeTextSobre(colorBase)

    // BoxWithConstraints és un Box que sap quina mida té (maxWidth, maxHeight).
    BoxWithConstraints(
        modifier = modifier
            .size(200.dp)
            // Capa 1: drawBehind dibuixa a mà, darrere del contingut del Box.
            .drawBehind {
                val radi = size.minDimension / 2
                // Una resplendor: un cercle que va de colorBase al centre a transparent a fora.
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(colorBase.copy(alpha = 0.6f), Color.Transparent),
                        center = center,
                        radius = radi
                    ),
                    radius = radi
                )
                // 24 rajos: es dibuixa sempre el mateix raig cap amunt, però girant el llenç.
                val quantitat = 24
                for (i in 0 until quantitat) {
                    rotate(degrees = i * 360f / quantitat) {
                        val punta = if (i % 2 == 0) 0f else radi * 0.25f  // un de llarg, un de curt
                        val raig = Path().apply {
                            moveTo(center.x, punta)
                            lineTo(center.x - radi * 0.09f, center.y)
                            lineTo(center.x + radi * 0.09f, center.y)
                            close()
                        }
                        drawPath(
                            path = raig,
                            brush = Brush.verticalGradient(
                                colors = listOf(colorDaurat.copy(alpha = 0.1f), colorDaurat),
                                startY = punta,
                                endY = center.y
                            )
                        )
                    }
                }
            },
        contentAlignment = Alignment.Center
    ) {
        // La insígnia està dissenyada per fer 200 dp. Si en fa 100, escala val 0.5f,
        // i totes les mides de dins (escut, cinta, icona, text) es multipliquen per escala.
        // Els rajos no ho necessiten: es dibuixen a partir de la mida del llenç.
        val escala = maxWidth / 200.dp

        // Capa 2: l'escut. shadow també retalla amb la forma.
        Box(
            modifier = Modifier
                .padding(bottom = 28.dp * escala)
                .size(width = 96.dp * escala, height = 116.dp * escala)
                .shadow(10.dp * escala, FormaEscut)
                .background(Brush.verticalGradient(listOf(colorBase, colorBaseFosc)))
                .border(4.dp * escala, colorDaurat, FormaEscut)
                .padding(9.dp * escala)
                // La vora discontínua: es demana el contorn de la forma i es dibuixa a ratlles.
                .drawBehind {
                    drawOutline(
                        outline = FormaEscut.createOutline(size, layoutDirection, this),
                        color = colorDaurat,
                        style = Stroke(
                            width = 1.5.dp.toPx() * escala,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f * escala, 6f * escala))
                        )
                    )
                },
            contentAlignment = Alignment.TopCenter
        ) {
            // Capa 3: les estrelles i la icona.
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(Modifier.height(6.dp * escala))
                Row {
                    repeat(3) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = colorDaurat, modifier = Modifier.size(14.dp * escala))
                    }
                }
                Spacer(Modifier.height(4.dp * escala))
                Icon(icona, contentDescription = null, tint = colorSobreBase, modifier = Modifier.size(44.dp * escala))
            }
        }

        // Capa 4: la cinta, enganxada a baix del Box.
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 26.dp * escala)
                .shadow(6.dp * escala, FormaCinta)
                .background(colorDaurat)
                .padding(horizontal = 26.dp * escala, vertical = 5.dp * escala)
        ) {
            Text(
                text = text.uppercase(),
                color = colorDeTextSobre(colorDaurat),
                fontWeight = FontWeight.Black,
                fontSize = MaterialTheme.typography.labelLarge.fontSize * escala,
                letterSpacing = 2.sp * escala
            )
        }
    }
}

// endregion

// region Previsualitzacions

/** Totes les insígnies, amb les dades de mostra i els colors per defecte. */
@Preview(showBackground = true)
@Composable
private fun InsigniesPreview() {
    val guerrer = DadesDeMostra.llegenda
    val rang = guerrer.rangMilitar
    val habilitat = Guerrer.Habilitat.COMBAT
    val equipament = Guerrer.Equipament.ESCUT
    val filosofia = DadesDeMostra.clan.filosofia
    GuerrersTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                InsigniaRodona(painterResource(iconaDe(rang)), descripcio = stringResource(textDe(rang)))
                InsigniaHexagonal(painterResource(iconaDe(equipament)), descripcio = stringResource(textDe(equipament)))
                InsigniaAnell(painterResource(iconaDe(filosofia)), descripcio = stringResource(textDe(filosofia)))
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                InsigniaBala(painterResource(iconaDe(rang)), stringResource(textDe(rang)))
                InsigniaTallada(painterResource(iconaDe(habilitat)), stringResource(textDe(habilitat)))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                //InsigniaPeno(rememberVectorPainter(Icons.Default.Check), stringResource(R.string.estat_en_missio))
                InsigniaPeno(
                    rememberVectorPainter(Icons.Default.Close),
                    colorFons = MaterialTheme.colorScheme.secondary,
                    colorContingut = MaterialTheme.colorScheme.onSecondary
                )
            }
        }
    }
}

/** Les mateixes insígnies amb el color de cada guerrer de mostra. */
@Preview(showBackground = true)
@Composable
private fun InsigniesAmbElColorDelGuerrerPreview() {
    GuerrersTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            for (guerrer in DadesDeMostra.guerrers) {
                val color = colorDesDeHex(guerrer.color)
                val sobreColor = colorDeTextSobre(color)
                val rang = guerrer.rangMilitar
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    InsigniaRodona(painterResource(iconaDe(rang)), colorFons = color, colorIcona = sobreColor)
                    InsigniaHexagonal(
                        painterResource(iconaDe(rang)),
                        colorFons = color.copy(alpha = 0.25f),
                        colorVora = color,
                        colorIcona = MaterialTheme.colorScheme.onSurface
                    )
                    InsigniaAnell(
                        painterResource(iconaDe(rang)),
                        colorAnell = color,
                        colorFons = MaterialTheme.colorScheme.surfaceVariant,
                        colorIcona = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    InsigniaBala(
                        painterResource(iconaDe(rang)),
                        stringResource(textDe(rang)),
                        colorFons = color,
                        colorContingut = sobreColor
                    )
                }
            }
        }
    }
}

/** Les insígnies només d'icona a 32, 48 i 80 dp: la icona creix amb la insígnia. */
@Preview(showBackground = true)
@Composable
private fun InsigniesDeDiversesMidesPreview() {
    val equipament = Guerrer.Equipament.ESCUT
    val mides = listOf(32.dp, 48.dp, 80.dp)
    GuerrersTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                for (mida in mides) {
                    InsigniaRodona(painterResource(iconaDe(equipament)), modifier = Modifier.size(mida))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                for (mida in mides) {
                    InsigniaHexagonal(painterResource(iconaDe(equipament)), modifier = Modifier.size(mida))
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                for (mida in mides) {
                    InsigniaAnell(painterResource(iconaDe(equipament)), modifier = Modifier.size(mida))
                }
            }
        }
    }
}

/** Les insígnies amb text també poden portar només la icona o només el text. */
@Preview(showBackground = true)
@Composable
private fun InsigniesNomesIconaONomesTextPreview() {
    val habilitat = Guerrer.Habilitat.MAGIA
    val text = stringResource(textDe(habilitat))
    // Cada insígnia rep el seu propi painterResource. Un mateix Painter compartit entre insígnies de
    // mides diferents es dibuixa malament: guarda el dibuix fet a una mida i el reaprofita a les altres.
    GuerrersTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                InsigniaBala(painterResource(iconaDe(habilitat)), text)
                InsigniaBala(text = text)
                InsigniaBala(icona = painterResource(iconaDe(habilitat)), descripcio = text)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                InsigniaTallada(painterResource(iconaDe(habilitat)), text)
                InsigniaTallada(text = text)
                InsigniaTallada(icona = painterResource(iconaDe(habilitat)), descripcio = text)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                InsigniaPeno(painterResource(iconaDe(habilitat)), text)
                InsigniaPeno(text = text)
                InsigniaPeno(icona = painterResource(iconaDe(habilitat)), descripcio = text)
            }
        }
    }
}

/** El penó s'adapta a la mida del modifier: petit (només icona), normal i gran. */
@Preview(showBackground = true)
@Composable
private fun PenoDeDiversesMidesPreview() {
    val habilitat = Guerrer.Habilitat.MAGIA
    GuerrersTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            InsigniaPeno(icona = painterResource(iconaDe(habilitat)), modifier = Modifier.size(36.dp, 42.dp))
            InsigniaPeno(painterResource(iconaDe(habilitat)), stringResource(textDe(habilitat)))
            InsigniaPeno(
                painterResource(iconaDe(habilitat)),
                stringResource(textDe(habilitat)),
                modifier = Modifier.size(120.dp, 140.dp)
            )
        }
    }
}

/** L'exemple avançat, amb el color d'un guerrer de mostra. */
@Preview(showBackground = true)
@Composable
private fun InsigniaDeLlegendaPreview() {
    val guerrer = DadesDeMostra.llegenda
    GuerrersTheme {
        InsigniaDeLlegenda(
            icona = painterResource(iconaDe(guerrer.rangMilitar)),
            text = stringResource(textDe(guerrer.rangMilitar)),
            colorBase = colorDesDeHex(guerrer.color),
            modifier = Modifier.padding(16.dp)
        )
    }
}



// endregion

// region Colors

/**
 * Converteix un color escrit en text, en format "#RRGGBB" (com el color d'un guerrer),
 * en un Color de Compose.
 */
fun colorDesDeHex(hex: String): Color = Color(android.graphics.Color.parseColor(hex))

/**
 * El color de text que es llegeix bé sobre el [fons]: negre si el fons és clar,
 * blanc si és fosc. La lluminositat (luminance) va de 0 (negre) a 1 (blanc).
 */
fun colorDeTextSobre(fons: Color): Color = if (fons.luminance() > 0.5f) Color.Black else Color.White

// endregion

