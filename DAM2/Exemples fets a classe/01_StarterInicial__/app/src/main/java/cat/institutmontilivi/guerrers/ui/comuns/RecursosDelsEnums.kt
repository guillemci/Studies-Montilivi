package cat.institutmontilivi.guerrers.ui.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import cat.institutmontilivi.guerrers.R
import cat.institutmontilivi.guerrers.model.Guerrer

@DrawableRes
fun iconDe(rang: Guerrer.Rang): Int  = when(rang) {
    Guerrer.Rang.NOVELL -> R.drawable.rang_novell
    Guerrer.Rang.SOLDAT -> R.drawable.rang_soldat
    Guerrer.Rang.VETERA -> R.drawable.rang_vetera
    Guerrer.Rang.OFICIAL -> R.drawable.rang_oficial
    Guerrer.Rang.CAP -> R.drawable.rang_cap
    Guerrer.Rang.GENERAL -> R.drawable.rang_general
    Guerrer.Rang.LLEGENDA -> R.drawable.rang_llegenda
}

@StringRes
fun textDe(rang: Guerrer.Rang): Int = when(rang){
    Guerrer.Rang.NOVELL -> R.string.rang_novell
    Guerrer.Rang.SOLDAT -> R.string.rang_soldat
    Guerrer.Rang.VETERA -> R.string.rang_vetera
    Guerrer.Rang.OFICIAL -> R.string.rang_oficial
    Guerrer.Rang.CAP -> R.string.rang_cap
    Guerrer.Rang.GENERAL -> R.string.rang_general
    Guerrer.Rang.LLEGENDA -> R.string.rang_llegenda
}
