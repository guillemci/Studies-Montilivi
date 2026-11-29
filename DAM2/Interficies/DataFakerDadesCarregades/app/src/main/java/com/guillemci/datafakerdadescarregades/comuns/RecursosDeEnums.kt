package com.guillemci.datafakerdadescarregades.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.R

@DrawableRes
fun iconaDe(genere : Joc.Genere) = when(genere) {
    Joc.Genere.ACCIO -> R.drawable.genere_accio
    Joc.Genere.AVENTURA -> R.drawable.genere_aventura
    Joc.Genere.ROL -> R.drawable.genere_rol
    Joc.Genere.ESTRATEGIA -> R.drawable.genere_estrategia
    Joc.Genere.SIMULACIO -> R.drawable.genere_simulacio
    Joc.Genere.ESPORTS -> R.drawable.genere_esports
    Joc.Genere.CARRERES -> R.drawable.genere_carreres
    Joc.Genere.PLATAFORMES -> R.drawable.genere_plataformes
    Joc.Genere.PUZZLE -> R.drawable.genere_puzzle
    Joc.Genere.TERROR -> R.drawable.genere_terror
    Joc.Genere.SUPERVIVENCIA -> R.drawable.genere_supervivencia
    Joc.Genere.MUSICAL -> R.drawable.genere_musical
}

@StringRes
fun textDe(genere: Joc.Genere) = when(genere) {
    Joc.Genere.ACCIO -> R.string.genere_accio
    Joc.Genere.AVENTURA -> R.string.genere_aventura
    Joc.Genere.ROL -> R.string.genere_rol
    Joc.Genere.ESTRATEGIA -> R.string.genere_estrategia
    Joc.Genere.SIMULACIO -> R.string.genere_simulacio
    Joc.Genere.ESPORTS -> R.string.genere_esports
    Joc.Genere.CARRERES -> R.string.genere_carreres
    Joc.Genere.PLATAFORMES -> R.string.genere_plataformes
    Joc.Genere.PUZZLE -> R.string.genere_puzzle
    Joc.Genere.TERROR -> R.string.genere_terror
    Joc.Genere.SUPERVIVENCIA -> R.string.genere_supervivencia
    Joc.Genere.MUSICAL -> R.string.genere_musical
}

@DrawableRes
fun iconaDe(pegi: Joc.PEGI) = when(pegi) {
    Joc.PEGI.PEGI_3 -> R.drawable.pegi_3
    Joc.PEGI.PEGI_7 -> R.drawable.pegi_7
    Joc.PEGI.PEGI_12 -> R.drawable.pegi_12
    Joc.PEGI.PEGI_16 -> R.drawable.pegi_16
    Joc.PEGI.PEGI_18 -> R.drawable.pegi_18
}

@StringRes
fun textDe(pegi: Joc.PEGI) = when(pegi) {
    Joc.PEGI.PEGI_3 -> R.string.pegi_3
    Joc.PEGI.PEGI_7 -> R.string.pegi_7
    Joc.PEGI.PEGI_12 -> R.string.pegi_12
    Joc.PEGI.PEGI_16 -> R.string.pegi_16
    Joc.PEGI.PEGI_18 -> R.string.pegi_18
}