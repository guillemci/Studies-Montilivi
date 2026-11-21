package com.guillemci.datafakerdadescarregades.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.guillemci.datafakerdadescarregades.R

private val OpenSans = FontFamily(
    Font(R.font.open_sans_regular, FontWeight.Normal),
    Font(R.font.open_sans_medium, FontWeight.Medium),
    Font(R.font.open_sans_bold, FontWeight.Bold)
)

private val Playwrite = FontFamily(
    Font(R.font.playwrite_fr_moderne_regular, FontWeight.Normal)
)

// Estils originals de Material 3
private val tipografiaPerDefecte = Typography()

// Aplicació de les nostres fonts
val Typography = tipografiaPerDefecte.copy(

    displayLarge = tipografiaPerDefecte.displayLarge.copy(fontFamily = Playwrite),
    displayMedium = tipografiaPerDefecte.displayMedium.copy(fontFamily = Playwrite),
    displaySmall = tipografiaPerDefecte.displaySmall.copy(fontFamily = Playwrite),

    headlineLarge = tipografiaPerDefecte.headlineLarge.copy(fontFamily = Playwrite),
    headlineMedium = tipografiaPerDefecte.headlineMedium.copy(fontFamily = Playwrite),
    headlineSmall = tipografiaPerDefecte.headlineSmall.copy(fontFamily = Playwrite),

    titleLarge = tipografiaPerDefecte.titleLarge.copy(fontFamily = OpenSans),
    titleMedium = tipografiaPerDefecte.titleMedium.copy(fontFamily = OpenSans),
    titleSmall = tipografiaPerDefecte.titleSmall.copy(fontFamily = OpenSans),

    bodyLarge = tipografiaPerDefecte.bodyLarge.copy(fontFamily = OpenSans),
    bodyMedium = tipografiaPerDefecte.bodyMedium.copy(fontFamily = OpenSans),
    bodySmall = tipografiaPerDefecte.bodySmall.copy(fontFamily = OpenSans),

    labelLarge = tipografiaPerDefecte.labelLarge.copy(fontFamily = OpenSans),
    labelMedium = tipografiaPerDefecte.labelMedium.copy(fontFamily = OpenSans),
    labelSmall = tipografiaPerDefecte.labelSmall.copy(fontFamily = OpenSans)
)