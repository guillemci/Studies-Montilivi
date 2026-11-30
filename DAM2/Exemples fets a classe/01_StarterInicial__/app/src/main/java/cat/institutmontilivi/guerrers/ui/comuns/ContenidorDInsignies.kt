////package cat.institutmontilivi.guerrers.ui.comuns
////
////import androidx.compose.foundation.layout.Arrangement
////import androidx.compose.foundation.layout.FlowRow
////import androidx.compose.runtime.Composable
////import androidx.compose.ui.Modifier
////import androidx.compose.ui.res.painterResource
////import androidx.compose.ui.tooling.preview.Preview
////import androidx.compose.ui.unit.dp
////import cat.institutmontilivi.dades.DadesDeMostra
////
////@Composable
////fun <@Composable T>ContenidorFlow(
////    valors : List<T>,
////    modifier : Modifier = Modifier,
////    insignia : @Composable (T) -> Unit
////) {
////    FlowRow(
////        modifier = modifier,
////        horizontalArrangement = Arrangement.spacedBy(8.dp),
////        verticalArrangement = Arrangement.spacedBy(8.dp)
////    ) {
////        for (valor in valors.take(maxim)) {
////            insignia(valor)
////        }
////    }
////}
////
////@Preview
////@Composable
////fun PreviewContenidors() {
////    val guerrer = DadesDeMostra.llegenda;
////
////    ContenidorFlow(valors = guerrer.equipament) {
////            equipament -> InsigniaHexagonal(icona = painterResource(iconaDe(equipament)))
////    }
////}
//
//package cat.institutmontilivi.guerrers.ui.comuns
//import androidx.compose.foundation.background
//import androidx.compose.foundation.horizontalScroll
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.FlowRow
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.alpha
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.graphics.Shape
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.res.stringResource
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.Dp
//import androidx.compose.ui.unit.dp
//import cat.institutmontilivi.guerrers.model.Guerrer
//import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme
//// Contenidors d'insígnies: mostren tots els valors que un guerrer té alhora d'una mateixa enumeració
//// (les habilitats, l'equipament, les tradicions d'un clan...).
////
//// Tots reben dues coses:
////  - valors: la llista de valors que s'han de mostrar;
////  - insignia: una funció componible que diu com es dibuixa UN valor. És un "slot": el contenidor
////    decideix ON va cada insígnia, i qui el crida decideix QUINA insígnia és.
////
//// <T> vol dir que la funció és genèrica: T pot ser qualsevol tipus (Guerrer.Habilitat,
//// Guerrer.Equipament, Clan.Tradicio...). El contenidor no ho necessita saber: només passa cada
//// valor a la funció insignia. Per exemple:
////
////     ContenidorFlux(guerrer.habilitatsEspecials) { habilitat ->
////         InsigniaTallada(painterResource(iconaDe(habilitat)), stringResource(textDe(habilitat)))
////     }
////
//// Com que insignia és l'últim paràmetre, es pot escriure fora dels parèntesis, com fem amb Row o Column.
//// region Contenidors
///** Totes les insígnies, una al costat de l'altra. Quan no caben, continuen a la línia següent. */
//@Composable
//fun <T> ContenidorFlux(
//    valors: List<T>,
//    modifier: Modifier = Modifier,
//    insignia: @Composable (T) -> Unit,
//) {
//    FlowRow(
//        modifier = modifier,
//        horizontalArrangement = Arrangement.spacedBy(8.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        for (valor in valors) {
//            insignia(valor)
//        }
//    }
//}
///**
// * Insígnies encavalcades, com les fotos dels participants d'un xat. Se'n mostren com a molt
// * [maxim]; si n'hi ha més, al final n'hi ha una amb quantes en falten ("+3").
// *
// * - L'encavalcament surt d'un espai NEGATIU entre els elements de la Row: cada insígnia comença
// *   12 dp abans que acabi l'anterior. La Row dibuixa els elements per ordre, i per això cada una
// *   queda damunt de l'anterior.
// * - Cada insígnia va dins d'una còpia una mica més gran de la seva [forma], pintada de [colorVora]
// *   (el color del fons). Aquest contorn la separa de la de sota. La [forma] ha de ser la mateixa que
// *   la de la insígnia: CircleShape per a InsigniaRodona, FormaHexagon per a InsigniaHexagonal...
// * - El contorn fa [mida]. La insígnia de dins no pot ser més gran que el lloc que té: si en demana
// *   més (InsigniaRodona en demana 48), s'encongeix fins que hi cap.
// * - Per això és per a insígnies NOMÉS D'ICONA (rodona, hexagonal, anell). Les que porten text no hi
// *   caben: ho mostra ContenidorSuperposatAmbCadaInsigniaPreview.
// */
//@Composable
//fun <T> ContenidorSuperposat(
//    valors: List<T>,
//    modifier: Modifier = Modifier,
//    maxim: Int = 4,
//    mida: Dp = 40.dp,
//    forma: Shape = CircleShape,
//    colorVora: Color = MaterialTheme.colorScheme.surface,
//    insignia: @Composable (T) -> Unit,
//) {
//    Row(
//        modifier = modifier,
//        horizontalArrangement = Arrangement.spacedBy((-12).dp)
//    ) {
//        for (valor in valors.take(maxim)) {
//            Box(
//                modifier = Modifier
//                    .size(mida)
//                    .clip(forma)
//                    .background(colorVora)
//                    .padding(2.dp),
//                contentAlignment = Alignment.Center
//            ) {
//                insignia(valor)
//            }
//        }
//        val queden = valors.size - maxim
//        if (queden > 0) {
//            Box(
//                modifier = Modifier
//                    .size(mida)
//                    .clip(forma)
//                    .background(colorVora)
//                    .padding(2.dp)
//                    .clip(forma)
//                    .background(MaterialTheme.colorScheme.secondaryContainer),
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    text = "+$queden",
//                    color = MaterialTheme.colorScheme.onSecondaryContainer,
//                    style = MaterialTheme.typography.labelLarge,
//                    fontWeight = FontWeight.Bold
//                )
//            }
//        }
//    }
//}
///**
// * Tots els valors possibles d'una enumeració: els que el guerrer té ([triats]) es veuen normals, i
// * els que no té, apagats (gairebé transparents). Així es veu d'un cop d'ull què té i què li falta.
// *
// * Tots els valors d'una enumeració s'obtenen amb `entries`: `Guerrer.Equipament.entries`.
// */
//@Composable
//fun <T> ContenidorColleccio(
//    tots: List<T>,
//    triats: List<T>,
//    modifier: Modifier = Modifier,
//    insignia: @Composable (T) -> Unit,
//) {
//    FlowRow(
//        modifier = modifier,
//        horizontalArrangement = Arrangement.spacedBy(8.dp),
//        verticalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        for (valor in tots) {
//            val elTe = valor in triats
//            // alpha: 1f és opac del tot; 0.25f deixa veure només una quarta part.
//            Box(modifier = Modifier.alpha(if (elTe) 1f else 0.25f)) {
//                insignia(valor)
//            }
//        }
//    }
//}
///**
// * Totes les insígnies en una sola fila. Si no hi caben, la fila es fa lliscar amb el dit.
// * horizontalScroll necessita saber fins on s'ha lliscat: ho guarda rememberScrollState().
// */
//@Composable
//fun <T> ContenidorLliscant(
//    valors: List<T>,
//    modifier: Modifier = Modifier,
//    insignia: @Composable (T) -> Unit,
//) {
//    Row(
//        modifier = modifier.horizontalScroll(rememberScrollState()),
//        horizontalArrangement = Arrangement.spacedBy(8.dp)
//    ) {
//        for (valor in valors) {
//            insignia(valor)
//        }
//    }
//}
//// endregion
//// region Previsualitzacions
///** Cada contenidor amb les dades de mostra i una de les insígnies. */
//@Preview(showBackground = true, widthDp = 360)
//@Composable
//private fun ContenidorsPreview() {
//    val guerrer = DadesDeMostra.llegenda
//    val clan = DadesDeMostra.clan
//    GuerrersTheme {
//        Column(
//            modifier = Modifier.padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(8.dp)
//        ) {
//            TitolDeSeccio("Flux: habilitats")
//            ContenidorFlux(Guerrer.Habilitat.entries) { habilitat ->
//                InsigniaTallada(painterResource(iconaDe(habilitat)), stringResource(textDe(habilitat)))
//            }
//            TitolDeSeccio("Superposat: equipament")
//            ContenidorSuperposat(guerrer.equipament) { equipament ->
//                InsigniaRodona(painterResource(iconaDe(equipament)))
//            }
//            ContenidorSuperposat(Guerrer.Equipament.entries) { equipament ->
//                InsigniaRodona(painterResource(iconaDe(equipament)))
//            }
//            ContenidorSuperposat(Guerrer.Equipament.entries, forma = FormaHexagon) { equipament ->
//                InsigniaHexagonal(painterResource(iconaDe(equipament)))
//            }
//            TitolDeSeccio("Col·lecció: equipament")
//            ContenidorColleccio(Guerrer.Equipament.entries, guerrer.equipament) { equipament ->
//                InsigniaHexagonal(painterResource(iconaDe(equipament)))
//            }
//            TitolDeSeccio("Lliscant: tradicions del clan")
//            ContenidorLliscant(clan.tradicions) { tradicio ->
//                InsigniaBala(painterResource(iconaDe(tradicio)), stringResource(textDe(tradicio)))
//            }
//            ContenidorLliscant(Guerrer.Habilitat.entries) { habilitat ->
//                InsigniaBala(painterResource(iconaDe(habilitat)), stringResource(textDe(habilitat)))
//            }
//        }
//    }
//}
///** Els mateixos contenidors amb les dades de cada guerrer de mostra i el seu color. */
//@Preview(showBackground = true, widthDp = 360)
//@Composable
//private fun ContenidorsDeCadaGuerrerPreview() {
//    GuerrersTheme {
//        Column(
//            modifier = Modifier.padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(12.dp)
//        ) {
//            for (guerrer in DadesDeMostra.guerrers) {
//                val color = colorDesDeHex(guerrer.color)
//                TitolDeSeccio(guerrer.nom)
//                ContenidorFlux(guerrer.habilitatsEspecials) { habilitat ->
//                    InsigniaTallada(
//                        painterResource(iconaDe(habilitat)),
//                        stringResource(textDe(habilitat)),
//                        colorFons = color,
//                        colorContingut = colorDeTextSobre(color)
//                    )
//                }
//                ContenidorColleccio(Guerrer.Equipament.entries, guerrer.equipament) { equipament ->
//                    InsigniaHexagonal(
//                        painterResource(iconaDe(equipament)),
//                        colorFons = color.copy(alpha = 0.25f),
//                        colorVora = color,
//                        colorIcona = MaterialTheme.colorScheme.onSurface
//                    )
//                }
//            }
//        }
//    }
//}
///**
// * El ContenidorSuperposat amb cada insígnia, i la forma que li toca.
// * Totes les insígnies hi queden bé si només porten icona. Amb text, no: el contenidor les fa
// * quadrades de [mida] i el text no hi cap.
// */
//@Preview(showBackground = true, widthDp = 360)
//@Composable
//private fun ContenidorSuperposatAmbCadaInsigniaPreview() {
//    val valors = Guerrer.Equipament.entries
//    GuerrersTheme {
//        Column(
//            modifier = Modifier.padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(8.dp)
//        ) {
//            TitolDeSeccio("Hi queden bé: només icona")
//            Text("InsigniaRodona")
//            ContenidorSuperposat(valors) { equipament ->
//                InsigniaRodona(painterResource(iconaDe(equipament)))
//            }
//            Text("InsigniaHexagonal, amb forma = FormaHexagon")
//            ContenidorSuperposat(valors, forma = FormaHexagon) { equipament ->
//                InsigniaHexagonal(painterResource(iconaDe(equipament)))
//            }
//            Text("InsigniaAnell")
//            ContenidorSuperposat(valors) { equipament ->
//                InsigniaAnell(painterResource(iconaDe(equipament)))
//            }
//            Text("InsigniaBala, amb forma = FormaBala")
//            ContenidorSuperposat(valors, forma = FormaBala) { equipament ->
//                InsigniaBala(icona = painterResource(iconaDe(equipament)))
//            }
//            Text("InsigniaTallada, amb forma = FormaTallada")
//            ContenidorSuperposat(valors, forma = FormaTallada) { equipament ->
//                InsigniaTallada(icona = painterResource(iconaDe(equipament)))
//            }
//            Text("InsigniaPeno, amb forma = FormaPeno")
//            ContenidorSuperposat(valors, forma = FormaPeno) { equipament ->
//                InsigniaPeno(icona = painterResource(iconaDe(equipament)))
//            }
//            TitolDeSeccio("No hi queden bé: amb text")
//            Text("InsigniaBala")
//            ContenidorSuperposat(valors, forma = FormaBala) { equipament ->
//                InsigniaBala(painterResource(iconaDe(equipament)), stringResource(textDe(equipament)))
//            }
//            Text("InsigniaPeno")
//            ContenidorSuperposat(valors, forma = FormaPeno) { equipament ->
//                InsigniaPeno(painterResource(iconaDe(equipament)), stringResource(textDe(equipament)))
//            }
//        }
//    }
//}
//// endregion