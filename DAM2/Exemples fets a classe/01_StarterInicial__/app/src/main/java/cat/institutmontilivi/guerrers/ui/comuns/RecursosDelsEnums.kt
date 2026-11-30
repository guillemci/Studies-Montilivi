package cat.institutmontilivi.guerrers.ui.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Clan
import cat.institutmontilivi.guerrers.model.Guerrer
import cat.institutmontilivi.guerrers.model.Territori
import cat.institutmontilivi.guerrers.ui.theme.GuerrersTheme

// Per a cada valor d'una enumeració, la seva icona (R.drawable) i el seu text (R.string).
// Les funcions tenen el mateix nom per a totes les enumeracions (iconaDe i textDe):
// Kotlin tria la correcta segons el tipus del paràmetre (sobrecàrrega).
// El `when` ha de cobrir tots els valors: si algun dia se n'afegeix un, no compilarà fins que
// no se li posi icona i text.

// region Guerrer.Rang
@DrawableRes
fun iconaDe(rang: Guerrer.Rang): Int = when (rang) {
    Guerrer.Rang.NOVELL -> R.drawable.rang_novell
    Guerrer.Rang.SOLDAT -> R.drawable.rang_soldat
    Guerrer.Rang.VETERA -> R.drawable.rang_vetera
    Guerrer.Rang.OFICIAL -> R.drawable.rang_oficial
    Guerrer.Rang.CAP -> R.drawable.rang_cap
    Guerrer.Rang.GENERAL -> R.drawable.rang_general
    Guerrer.Rang.LLEGENDA -> R.drawable.rang_llegenda
}

@StringRes
fun textDe(rang: Guerrer.Rang): Int = when (rang) {
    Guerrer.Rang.NOVELL -> R.string.rang_novell
    Guerrer.Rang.SOLDAT -> R.string.rang_soldat
    Guerrer.Rang.VETERA -> R.string.rang_vetera
    Guerrer.Rang.OFICIAL -> R.string.rang_oficial
    Guerrer.Rang.CAP -> R.string.rang_cap
    Guerrer.Rang.GENERAL -> R.string.rang_general
    Guerrer.Rang.LLEGENDA -> R.string.rang_llegenda
}
// endregion

// region Guerrer.Equipament
@DrawableRes
fun iconaDe(equipament: Guerrer.Equipament): Int = when (equipament) {
    Guerrer.Equipament.ESPASA -> R.drawable.equipament_espasa
    Guerrer.Equipament.DESTRAL -> R.drawable.equipament_destral
    Guerrer.Equipament.LLANSA -> R.drawable.equipament_llansa
    Guerrer.Equipament.ARC -> R.drawable.equipament_arc
    Guerrer.Equipament.ARMADURA -> R.drawable.equipament_armadura
    Guerrer.Equipament.ESCUT -> R.drawable.equipament_escut
    Guerrer.Equipament.CASC -> R.drawable.equipament_casc
    Guerrer.Equipament.CAVALL -> R.drawable.equipament_cavall
    Guerrer.Equipament.POCIO_CURACIO -> R.drawable.equipament_pocio_curacio
    Guerrer.Equipament.DAGA -> R.drawable.equipament_daga
    Guerrer.Equipament.MARTELL -> R.drawable.equipament_martell
    Guerrer.Equipament.FONA -> R.drawable.equipament_fona
}

@StringRes
fun textDe(equipament: Guerrer.Equipament): Int = when (equipament) {
    Guerrer.Equipament.ESPASA -> R.string.equipament_espasa
    Guerrer.Equipament.DESTRAL -> R.string.equipament_destral
    Guerrer.Equipament.LLANSA -> R.string.equipament_llansa
    Guerrer.Equipament.ARC -> R.string.equipament_arc
    Guerrer.Equipament.ARMADURA -> R.string.equipament_armadura
    Guerrer.Equipament.ESCUT -> R.string.equipament_escut
    Guerrer.Equipament.CASC -> R.string.equipament_casc
    Guerrer.Equipament.CAVALL -> R.string.equipament_cavall
    Guerrer.Equipament.POCIO_CURACIO -> R.string.equipament_pocio_curacio
    Guerrer.Equipament.DAGA -> R.string.equipament_daga
    Guerrer.Equipament.MARTELL -> R.string.equipament_martell
    Guerrer.Equipament.FONA -> R.string.equipament_fona
}
// endregion

// region Guerrer.Habilitat
@DrawableRes
fun iconaDe(habilitat: Guerrer.Habilitat): Int = when (habilitat) {
    Guerrer.Habilitat.COMBAT -> R.drawable.habilitat_combat
    Guerrer.Habilitat.ESTRATEGIA -> R.drawable.habilitat_estrategia
    Guerrer.Habilitat.VIGILANCIA -> R.drawable.habilitat_vigilancia
    Guerrer.Habilitat.ESPIONATGE -> R.drawable.habilitat_espionatge
    Guerrer.Habilitat.EXPLORACIO -> R.drawable.habilitat_exploracio
    Guerrer.Habilitat.MAGIA -> R.drawable.habilitat_magia
    Guerrer.Habilitat.CURACIO -> R.drawable.habilitat_curacio
    Guerrer.Habilitat.SIGIL -> R.drawable.habilitat_sigil
}

@StringRes
fun textDe(habilitat: Guerrer.Habilitat): Int = when (habilitat) {
    Guerrer.Habilitat.COMBAT -> R.string.habilitat_combat
    Guerrer.Habilitat.ESTRATEGIA -> R.string.habilitat_estrategia
    Guerrer.Habilitat.VIGILANCIA -> R.string.habilitat_vigilancia
    Guerrer.Habilitat.ESPIONATGE -> R.string.habilitat_espionatge
    Guerrer.Habilitat.EXPLORACIO -> R.string.habilitat_exploracio
    Guerrer.Habilitat.MAGIA -> R.string.habilitat_magia
    Guerrer.Habilitat.CURACIO -> R.string.habilitat_curacio
    Guerrer.Habilitat.SIGIL -> R.string.habilitat_sigil
}
// endregion

// region Guerrer.Batalla.Resultat (només té text)
@StringRes
fun textDe(resultat: Guerrer.Batalla.Resultat): Int = when (resultat) {
    Guerrer.Batalla.Resultat.VICTORIA -> R.string.resultat_victoria
    Guerrer.Batalla.Resultat.DERROTA -> R.string.resultat_derrota
    Guerrer.Batalla.Resultat.EMPAT -> R.string.resultat_empat
    Guerrer.Batalla.Resultat.RETIRADA -> R.string.resultat_retirada
}
// endregion

// region Clan.Filosofia
@DrawableRes
fun iconaDe(filosofia: Clan.Filosofia): Int = when (filosofia) {
    Clan.Filosofia.HONOR -> R.drawable.filosofia_honor
    Clan.Filosofia.PODER -> R.drawable.filosofia_poder
    Clan.Filosofia.SAVIESA -> R.drawable.filosofia_saviesa
    Clan.Filosofia.LLEIALTAT -> R.drawable.filosofia_lleialtat
    Clan.Filosofia.LLIBERTAT -> R.drawable.filosofia_llibertat
    Clan.Filosofia.JUSTICIA -> R.drawable.filosofia_justicia
    Clan.Filosofia.VALOR -> R.drawable.filosofia_valor
    Clan.Filosofia.COMPASSIO -> R.drawable.filosofia_compassio
}

@StringRes
fun textDe(filosofia: Clan.Filosofia): Int = when (filosofia) {
    Clan.Filosofia.HONOR -> R.string.filosofia_honor
    Clan.Filosofia.PODER -> R.string.filosofia_poder
    Clan.Filosofia.SAVIESA -> R.string.filosofia_saviesa
    Clan.Filosofia.LLEIALTAT -> R.string.filosofia_lleialtat
    Clan.Filosofia.LLIBERTAT -> R.string.filosofia_llibertat
    Clan.Filosofia.JUSTICIA -> R.string.filosofia_justicia
    Clan.Filosofia.VALOR -> R.string.filosofia_valor
    Clan.Filosofia.COMPASSIO -> R.string.filosofia_compassio
}
// endregion

// region Clan.Tradicio
@DrawableRes
fun iconaDe(tradicio: Clan.Tradicio): Int = when (tradicio) {
    Clan.Tradicio.RELIGIOSA -> R.drawable.tradicio_religiosa
    Clan.Tradicio.MILITAR -> R.drawable.tradicio_militar
    Clan.Tradicio.SOCIAL -> R.drawable.tradicio_social
    Clan.Tradicio.CULTURAL -> R.drawable.tradicio_cultural
    Clan.Tradicio.FESTIVA -> R.drawable.tradicio_festiva
}

@StringRes
fun textDe(tradicio: Clan.Tradicio): Int = when (tradicio) {
    Clan.Tradicio.RELIGIOSA -> R.string.tradicio_religiosa
    Clan.Tradicio.MILITAR -> R.string.tradicio_militar
    Clan.Tradicio.SOCIAL -> R.string.tradicio_social
    Clan.Tradicio.CULTURAL -> R.string.tradicio_cultural
    Clan.Tradicio.FESTIVA -> R.string.tradicio_festiva
}
// endregion

// region Territori.Clima
@DrawableRes
fun iconaDe(clima: Territori.Clima): Int = when (clima) {
    Territori.Clima.TEMPERAT -> R.drawable.clima_temperat
    Territori.Clima.CONTINENTAL -> R.drawable.clima_continental
    Territori.Clima.MEDITERRANI -> R.drawable.clima_mediterrani
    Territori.Clima.POLAR -> R.drawable.clima_polar
    Territori.Clima.TROPICAL -> R.drawable.clima_tropical
    Territori.Clima.DESERTIC -> R.drawable.clima_desertic
    Territori.Clima.MUNTANYOS -> R.drawable.clima_muntanyos
}

@StringRes
fun textDe(clima: Territori.Clima): Int = when (clima) {
    Territori.Clima.TEMPERAT -> R.string.clima_temperat
    Territori.Clima.CONTINENTAL -> R.string.clima_continental
    Territori.Clima.MEDITERRANI -> R.string.clima_mediterrani
    Territori.Clima.POLAR -> R.string.clima_polar
    Territori.Clima.TROPICAL -> R.string.clima_tropical
    Territori.Clima.DESERTIC -> R.string.clima_desertic
    Territori.Clima.MUNTANYOS -> R.string.clima_muntanyos
}
// endregion

// region Territori.TipusTerritori
@DrawableRes
fun iconaDe(tipus: Territori.TipusTerritori): Int = when (tipus) {
    Territori.TipusTerritori.MUNTANYA -> R.drawable.terreny_muntanya
    Territori.TipusTerritori.PLA -> R.drawable.terreny_pla
    Territori.TipusTerritori.COSTA -> R.drawable.terreny_costa
    Territori.TipusTerritori.DESERT -> R.drawable.terreny_desert
    Territori.TipusTerritori.SELVA -> R.drawable.terreny_selva
    Territori.TipusTerritori.GLACIAR -> R.drawable.terreny_glaciar
}

@StringRes
fun textDe(tipus: Territori.TipusTerritori): Int = when (tipus) {
    Territori.TipusTerritori.MUNTANYA -> R.string.terreny_muntanya
    Territori.TipusTerritori.PLA -> R.string.terreny_pla
    Territori.TipusTerritori.COSTA -> R.string.terreny_costa
    Territori.TipusTerritori.DESERT -> R.string.terreny_desert
    Territori.TipusTerritori.SELVA -> R.string.terreny_selva
    Territori.TipusTerritori.GLACIAR -> R.string.terreny_glaciar
}
// endregion

// region Previsualització: totes les icones amb el seu text (FilaDeValor és a ComponiblesComuns.kt)


@Composable
fun TitolDeSeccio(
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

@Preview(showBackground = true, heightDp = 1900)
@Composable
private fun RecursosDelsEnumsPreview() {
    GuerrersTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            TitolDeSeccio("Rangs")
            for (rang in Guerrer.Rang.entries) FilaDeValor(iconaDe(rang), textDe(rang))
            TitolDeSeccio("Equipament")
            for (equipament in Guerrer.Equipament.entries) FilaDeValor(iconaDe(equipament), textDe(equipament))
            TitolDeSeccio("Habilitats")
            for (habilitat in Guerrer.Habilitat.entries) FilaDeValor(iconaDe(habilitat), textDe(habilitat))
            TitolDeSeccio("Filosofies")
            for (filosofia in Clan.Filosofia.entries) FilaDeValor(iconaDe(filosofia), textDe(filosofia))
            TitolDeSeccio("Tradicions")
            for (tradicio in Clan.Tradicio.entries) FilaDeValor(iconaDe(tradicio), textDe(tradicio))
            TitolDeSeccio("Climes")
            for (clima in Territori.Clima.entries) FilaDeValor(iconaDe(clima), textDe(clima))
            TitolDeSeccio("Terrenys")
            for (tipus in Territori.TipusTerritori.entries) FilaDeValor(iconaDe(tipus), textDe(tipus))
        }
    }
}
// endregion
