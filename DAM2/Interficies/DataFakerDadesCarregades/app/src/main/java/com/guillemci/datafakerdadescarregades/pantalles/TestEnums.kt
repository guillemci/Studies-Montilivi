package com.guillemci.datafakerdadescarregades.pantalles

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import cat.institutmontilivi.guerrers.model.Joc
import com.guillemci.datafakerdadescarregades.R
import com.guillemci.datafakerdadescarregades.comuns.iconaDe
import com.guillemci.datafakerdadescarregades.comuns.textDe
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import cat.institutmontilivi.guerrers.model.Empresa
import cat.institutmontilivi.guerrers.model.Equip

@Preview
@Composable
fun TestEnumsPreview() {
    TestEnums()
}

@Composable
private fun TitolSeccio(titol: String) {
    Text(
        text = titol,
        style = MaterialTheme.typography.titleLarge,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    )
}

@Composable
private fun FilaEnum(@DrawableRes icona: Int, @StringRes text: Int) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(id = icona),
            contentDescription = stringResource(id = text)
        )
        Text(text = stringResource(id = text))
    }
}

@Composable
fun TestEnums() {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(bottom = 10.dp)) {
        item { TitolSeccio("Generes") }
        items(Joc.Genere.entries) { FilaEnum(iconaDe(it), textDe(it)) }

        item { TitolSeccio("Pegi") }
        items(Joc.PEGI.entries) { FilaEnum(iconaDe(it), textDe(it)) }

        item { TitolSeccio("Tipus Empresa") }
        items(Empresa.TipusEmpresa.entries) { FilaEnum(iconaDe(it), textDe(it)) }

        item { TitolSeccio("Estat Empresa") }
        items(Empresa.EstatEmpresa.entries) { FilaEnum(iconaDe(it), textDe(it)) }

        item { TitolSeccio("Especialitat Equip") }
        items(Equip.Especialitat.entries) { FilaEnum(iconaDe(it), textDe(it)) }

        item { TitolSeccio("Tiers Equip") }
        items(Equip.TierEquip.entries) { FilaEnum(iconaDe(it), textDe(it)) }
    }
}