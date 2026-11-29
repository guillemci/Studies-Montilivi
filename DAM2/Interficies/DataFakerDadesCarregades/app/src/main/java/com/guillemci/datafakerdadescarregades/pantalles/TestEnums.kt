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
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun TestEnumsPreview() {
    TestEnums()
}

@Composable
fun TestEnums() {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(bottom = 10.dp)) {
        items(Joc.Genere.entries) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Icon(
                    painter = painterResource(id = iconaDe(it)),
                    contentDescription = stringResource(id = textDe(it))
                )
                Text(text = stringResource(id = textDe(it)))
            }
        }
        items(Joc.PEGI.entries) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Icon(
                    painter = painterResource(id = iconaDe(it)),
                    contentDescription = stringResource(id = textDe(it))
                )
                Text(text = stringResource(id = textDe(it)))
            }
        }
    }
}
