package cat.institutmontilivi.guerrers.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import cat.institutmontilivi.guerrers.R

/** Lletra de plantilla militar, per a títols. Només té un gruix. */
val BlackOpsOne = FontFamily(
    Font(R.font.black_ops_one)
)

/** Lletra per als textos. Un fitxer per a cada gruix. */
val Barlow = FontFamily(
    Font(R.font.barlow_regular, FontWeight.Normal),
    Font(R.font.barlow_medium, FontWeight.Medium),
    Font(R.font.barlow_semibold, FontWeight.SemiBold),
    Font(R.font.barlow_bold, FontWeight.Bold),
)

// Els estils de Material 3 amb les mides i els gruixos per defecte
private val perDefecte = Typography()

/**
 * Estils de text de l'app: es manté la mida i el gruix de cada estil de Material 3 i només
 * se'n canvia la font.
 * - display, headline i titleLarge (títols grans): Black Ops One.
 * - titleMedium, titleSmall, body i label (la resta): Barlow.
 */
val Typography = Typography(
    displayLarge = perDefecte.displayLarge.copy(fontFamily = BlackOpsOne),
    displayMedium = perDefecte.displayMedium.copy(fontFamily = BlackOpsOne),
    displaySmall = perDefecte.displaySmall.copy(fontFamily = BlackOpsOne),

    headlineLarge = perDefecte.headlineLarge.copy(fontFamily = BlackOpsOne),
    headlineMedium = perDefecte.headlineMedium.copy(fontFamily = BlackOpsOne),
    headlineSmall = perDefecte.headlineSmall.copy(fontFamily = BlackOpsOne),

    titleLarge = perDefecte.titleLarge.copy(fontFamily = BlackOpsOne),
    titleMedium = perDefecte.titleMedium.copy(fontFamily = Barlow),
    titleSmall = perDefecte.titleSmall.copy(fontFamily = Barlow),

    bodyLarge = perDefecte.bodyLarge.copy(fontFamily = Barlow),
    bodyMedium = perDefecte.bodyMedium.copy(fontFamily = Barlow),
    bodySmall = perDefecte.bodySmall.copy(fontFamily = Barlow),

    labelLarge = perDefecte.labelLarge.copy(fontFamily = Barlow),
    labelMedium = perDefecte.labelMedium.copy(fontFamily = Barlow),
    labelSmall = perDefecte.labelSmall.copy(fontFamily = Barlow),
)
