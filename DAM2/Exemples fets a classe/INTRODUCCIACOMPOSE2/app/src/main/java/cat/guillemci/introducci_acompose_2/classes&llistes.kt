package cat.guillemci.introducci_acompose_2

import androidx.compose.ui.graphics.Color

data class Coloret(
    val nom: String,
    val traduccio: String,
    val color: Color
) {
    var id = color.toString()
        get() = field
}

val llistaColors = mutableListOf<Coloret>(
    Coloret("Rosa", "Pink", Color(0xFFFFABE1)),
    Coloret("Gris", "Grey", Color(0xFF8A98B1)),
    Coloret("Blanc", "White", Color(0xFFFFFFFF)),
    Coloret("Verd", "Green", Color(0xFF769A76)),
    Coloret("Blau", "Blue", Color(0xFF2471E0)),
    Coloret("Groc", "Yellow", Color(0xFFEFEA2A)),
    Coloret("Vermell", "Red", Color(0xFFA51E30)),
    Coloret("Lila", "Purple", Color(0xFF8E549F)),
    Coloret("Lavanda", "Lavender", Color(0xFFAB86FF)),
    Coloret("Préssec", "Peach", Color(0xFFF6B068)),
    Coloret("Blau cel", "Sky blue", Color(0xFF64D0DA))
)