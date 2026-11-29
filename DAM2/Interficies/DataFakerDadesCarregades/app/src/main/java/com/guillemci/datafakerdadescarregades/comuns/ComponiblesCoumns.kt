package com.guillemci.datafakerdadescarregades.comuns

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

fun colorDesDeHex(codiColor : String) = Color(android.graphics.Color.parseColor(codiColor))

fun colorDeTextSobre(color: Color) : Color {
    var colorRetornar = Color.Black

    if (color.luminance() > 0.5)
        colorRetornar = Color.White

    return colorRetornar
}

