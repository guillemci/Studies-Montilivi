package cat.guillemci.myapplicrearcomposables

import androidx.compose.ui.graphics.Color
import cat.guillemci.myapplicrearcomposables.model.Planeta

val planetes: List<Planeta> = listOf(
    Planeta(1, "Mercuri", Color(0xFF9E9E9E)),
    Planeta(2, "Venus", Color(0xFFE6C27A)),
    Planeta(3, "Terra", Color(0xFF2196F3)),
    Planeta(4, "Mart", Color(0xFFE53935)),
    Planeta(5, "Júpiter", Color(0xFFD4A373)),
    Planeta(6, "Saturn", Color(0xFFF4D58D)),
    Planeta(7, "Urà", Color(0xFF80DEEA)),
    Planeta(8, "Neptú", Color(0xFF304FFE)),

    // Planetes nans
    Planeta(9, "Plutó", Color(0xFFBCAAA4)),
    Planeta(10, "Ceres", Color(0xFF757575)),
    Planeta(11, "Eris", Color(0xFFD7CCC8)),
    Planeta(12, "Haumea", Color(0xFFB0BEC5)),
    Planeta(13, "Makemake", Color(0xFFBC6C25)),

    // Exoplanetes (fora del sistema solar)
    Planeta(14, "Kepler-22b", Color(0xFF26A69A)),
    Planeta(15, "Proxima b", Color(0xFF8E24AA)),
    Planeta(16, "51 Pegasi b", Color(0xFFFF7043)),
    Planeta(17, "TRAPPIST-1e", Color(0xFF66BB6A)),
    Planeta(18, "Kepler-186f", Color(0xFF5C6BC0)),
    Planeta(19, "HD 209458 b", Color(0xFFFFCA28)),
    Planeta(20, "WASP-12b", Color(0xFF6D4C41))
)