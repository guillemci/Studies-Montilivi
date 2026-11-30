package com.guillemci.datafakerdadescarregades.comuns

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.R

// ───────────── Joc.Genere ─────────────
@DrawableRes
fun iconaDe(genere: Joc.Genere) = when (genere) {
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
fun textDe(genere: Joc.Genere) = when (genere) {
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

// ───────────── Joc.PEGI ─────────────
@DrawableRes
fun iconaDe(pegi: Joc.PEGI) = when (pegi) {
    Joc.PEGI.PEGI_3 -> R.drawable.pegi_3
    Joc.PEGI.PEGI_7 -> R.drawable.pegi_7
    Joc.PEGI.PEGI_12 -> R.drawable.pegi_12
    Joc.PEGI.PEGI_16 -> R.drawable.pegi_16
    Joc.PEGI.PEGI_18 -> R.drawable.pegi_18
}

@StringRes
fun textDe(pegi: Joc.PEGI) = when (pegi) {
    Joc.PEGI.PEGI_3 -> R.string.pegi_3
    Joc.PEGI.PEGI_7 -> R.string.pegi_7
    Joc.PEGI.PEGI_12 -> R.string.pegi_12
    Joc.PEGI.PEGI_16 -> R.string.pegi_16
    Joc.PEGI.PEGI_18 -> R.string.pegi_18
}

// ───────────── Empresa.TipusEmpresa ─────────────
@DrawableRes
fun iconaDe(tipus: Empresa.TipusEmpresa) = when (tipus) {
    Empresa.TipusEmpresa.DESENVOLUPADORA -> R.drawable.tipusempresa_desenvolupadora
    Empresa.TipusEmpresa.DISTRIBUIDORA -> R.drawable.tipusempresa_distribuidora
    Empresa.TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA -> R.drawable.tipusempresa_desenvolupadora_i_distribuidora
    Empresa.TipusEmpresa.EDITORA -> R.drawable.tipusempresa_editora
    Empresa.TipusEmpresa.ESTUDI_INDEPENDENT -> R.drawable.tipusempresa_estudi_independent
    Empresa.TipusEmpresa.SUBSIDIARIA -> R.drawable.tipusempresa_subsidiaria
    Empresa.TipusEmpresa.EMPRESA_DE_SERVEIS -> R.drawable.tipusempresa_empresa_de_serveis
    Empresa.TipusEmpresa.EMPRESA_TECNOLOGICA -> R.drawable.tipusempresa_empresa_tecnologica
    Empresa.TipusEmpresa.MULTINACIONAL -> R.drawable.tipusempresa_multinacional
    Empresa.TipusEmpresa.STARTUP -> R.drawable.tipusempresa_startup
    Empresa.TipusEmpresa.ALTRA -> R.drawable.tipusempresa_altra
}

@StringRes
fun textDe(tipus: Empresa.TipusEmpresa) = when (tipus) {
    Empresa.TipusEmpresa.DESENVOLUPADORA -> R.string.tipusempresa_desenvolupadora
    Empresa.TipusEmpresa.DISTRIBUIDORA -> R.string.tipusempresa_distribuidora
    Empresa.TipusEmpresa.DESENVOLUPADORA_I_DISTRIBUIDORA -> R.string.tipusempresa_desenvolupadora_i_distribuidora
    Empresa.TipusEmpresa.EDITORA -> R.string.tipusempresa_editora
    Empresa.TipusEmpresa.ESTUDI_INDEPENDENT -> R.string.tipusempresa_estudi_independent
    Empresa.TipusEmpresa.SUBSIDIARIA -> R.string.tipusempresa_subsidiaria
    Empresa.TipusEmpresa.EMPRESA_DE_SERVEIS -> R.string.tipusempresa_empresa_de_serveis
    Empresa.TipusEmpresa.EMPRESA_TECNOLOGICA -> R.string.tipusempresa_empresa_tecnologica
    Empresa.TipusEmpresa.MULTINACIONAL -> R.string.tipusempresa_multinacional
    Empresa.TipusEmpresa.STARTUP -> R.string.tipusempresa_startup
    Empresa.TipusEmpresa.ALTRA -> R.string.tipusempresa_altra
}

// ───────────── Empresa.EstatEmpresa ─────────────
@DrawableRes
fun iconaDe(estat: Empresa.EstatEmpresa) = when (estat) {
    Empresa.EstatEmpresa.ACTIVA -> R.drawable.estatempresa_activa
    Empresa.EstatEmpresa.INACTIVA -> R.drawable.estatempresa_inactiva
    Empresa.EstatEmpresa.EN_BANCARROTA -> R.drawable.estatempresa_en_bancarrota
    Empresa.EstatEmpresa.EN_REESTRUCTURACIO -> R.drawable.estatempresa_en_reestructuracio
    Empresa.EstatEmpresa.ADQUIRIDA -> R.drawable.estatempresa_adquirida
    Empresa.EstatEmpresa.FUSIONADA -> R.drawable.estatempresa_fusionada
    Empresa.EstatEmpresa.TANCADA -> R.drawable.estatempresa_tancada
}

@StringRes
fun textDe(estat: Empresa.EstatEmpresa) = when (estat) {
    Empresa.EstatEmpresa.ACTIVA -> R.string.estatempresa_activa
    Empresa.EstatEmpresa.INACTIVA -> R.string.estatempresa_inactiva
    Empresa.EstatEmpresa.EN_BANCARROTA -> R.string.estatempresa_en_bancarrota
    Empresa.EstatEmpresa.EN_REESTRUCTURACIO -> R.string.estatempresa_en_reestructuracio
    Empresa.EstatEmpresa.ADQUIRIDA -> R.string.estatempresa_adquirida
    Empresa.EstatEmpresa.FUSIONADA -> R.string.estatempresa_fusionada
    Empresa.EstatEmpresa.TANCADA -> R.string.estatempresa_tancada
}

// ───────────── Equip.Especialitat ─────────────
@DrawableRes
fun iconaDe(especialitat: Equip.Especialitat) = when (especialitat) {
    Equip.Especialitat.PROGRAMACIO -> R.drawable.especialitat_programacio
    Equip.Especialitat.DISSENY -> R.drawable.especialitat_disseny
    Equip.Especialitat.ART -> R.drawable.especialitat_art
    Equip.Especialitat.ANIMACIO -> R.drawable.especialitat_animacio
    Equip.Especialitat.GUIO -> R.drawable.especialitat_guio
    Equip.Especialitat.TESTING -> R.drawable.especialitat_testing
    Equip.Especialitat.PRODUCCIO -> R.drawable.especialitat_produccio
    Equip.Especialitat.SO -> R.drawable.especialitat_so
    Equip.Especialitat.MUSICA -> R.drawable.especialitat_musica
    Equip.Especialitat.GAMEPLAY -> R.drawable.especialitat_gameplay
    Equip.Especialitat.MODELATGE_3D -> R.drawable.especialitat_modelatge_3d
    Equip.Especialitat.UI_UX -> R.drawable.especialitat_ui_ux
}

@StringRes
fun textDe(especialitat: Equip.Especialitat) = when (especialitat) {
    Equip.Especialitat.PROGRAMACIO -> R.string.especialitat_programacio
    Equip.Especialitat.DISSENY -> R.string.especialitat_disseny
    Equip.Especialitat.ART -> R.string.especialitat_art
    Equip.Especialitat.ANIMACIO -> R.string.especialitat_animacio
    Equip.Especialitat.GUIO -> R.string.especialitat_guio
    Equip.Especialitat.TESTING -> R.string.especialitat_testing
    Equip.Especialitat.PRODUCCIO -> R.string.especialitat_produccio
    Equip.Especialitat.SO -> R.string.especialitat_so
    Equip.Especialitat.MUSICA -> R.string.especialitat_musica
    Equip.Especialitat.GAMEPLAY -> R.string.especialitat_gameplay
    Equip.Especialitat.MODELATGE_3D -> R.string.especialitat_modelatge_3d
    Equip.Especialitat.UI_UX -> R.string.especialitat_ui_ux
}

// ───────────── Equip.TierEquip ─────────────
@DrawableRes
fun iconaDe(tier: Equip.TierEquip) = when (tier) {
    Equip.TierEquip.ELIT -> R.drawable.tierequip_elit
    Equip.TierEquip.EXPERT -> R.drawable.tierequip_expert
    Equip.TierEquip.AVANCAT -> R.drawable.tierequip_avancat
    Equip.TierEquip.STANDARD -> R.drawable.tierequip_standard
}

@StringRes
fun textDe(tier: Equip.TierEquip) = when (tier) {
    Equip.TierEquip.ELIT -> R.string.tierequip_elit
    Equip.TierEquip.EXPERT -> R.string.tierequip_expert
    Equip.TierEquip.AVANCAT -> R.string.tierequip_avancat
    Equip.TierEquip.STANDARD -> R.string.tierequip_standard
}