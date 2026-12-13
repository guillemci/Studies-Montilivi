package com.guillemci.datafakerdadescarregades.comuns

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.dades.DadesDeMostra

@Composable
fun <T> ContenidorColleccioVertical(
    tots: List<T>,
    triats: List<T>,
    modifier: Modifier = Modifier,
    insignia: @Composable (T) -> Unit,
) {
    FlowColumn(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (valor in tots) {
            val elTe = valor in triats

            Box(modifier = Modifier.alpha(if (elTe) 1f else 0.25f)) {
                insignia(valor)
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 3000)
@Composable
private fun ContenidorsPreview() {

    val joc = DadesDeMostra.jocs[0]
    val equip = DadesDeMostra.equips[0]

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TitolDeSeccio("Col·lecció: cap valor seleccionat")

        Box(modifier = Modifier.size(250.dp)) {
            ContenidorColleccioVertical(
                tots = Equip.Especialitat.entries,
                triats = emptyList()
            ) { especialitat ->
                InsigniaHexagonal(
                    painterResource(iconaDe(especialitat))
                )
            }
        }

        TitolDeSeccio("Col·lecció: un sol valor seleccionat")

        Box(modifier = Modifier.size(250.dp)) {
            ContenidorColleccioVertical(
                tots = Joc.Genere.entries,
                triats = listOf(Joc.Genere.entries.first())
            ) { genere ->
                InsigniaHexagonal(
                    painterResource(iconaDe(genere))
                )
            }
        }

        // CAS 3: Tots els valors seleccionats
        TitolDeSeccio("Col·lecció: tots els valors seleccionats")

        Box(modifier = Modifier.size(250.dp)) {
            ContenidorColleccioVertical(
                tots = Joc.Genere.entries,
                triats = joc.generesJoc
            ) { genere ->
                InsigniaOctagonal(
                    icona = painterResource(iconaDe(genere))
                )
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 3000)
@Composable
private fun ContenidorDiagonalPreview() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TitolDeSeccio("Diagonal: cap valor seleccionat")

        ContenidorColleccioDiagonal(
            tots = Equip.Especialitat.entries,
            triats = emptyList()
        ) { especialitat ->
            InsigniaHexagonal(
                painterResource(iconaDe(especialitat))
            )
        }

        TitolDeSeccio("Diagonal: un sol valor seleccionat")

        ContenidorColleccioDiagonal(
            tots = Joc.Genere.entries,
            triats = listOf(Joc.Genere.entries.first())
        ) { genere ->
            InsigniaHexagonal(
                painterResource(iconaDe(genere))
            )
        }

        TitolDeSeccio("Diagonal: tots els valors seleccionats")

        ContenidorColleccioDiagonal(
            tots = Joc.Genere.entries,
            triats = Joc.Genere.entries
        ) { genere ->
            InsigniaHexagonal(
                painterResource(iconaDe(genere))
            )
        }
    }
}