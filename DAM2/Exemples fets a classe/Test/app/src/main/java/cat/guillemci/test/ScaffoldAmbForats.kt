package cat.guillemci.test

import android.R.attr.contentDescription
import android.R.attr.padding
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun barraSuperior(titol: String) {
    TopAppBar(
        title = {Text(titol)},
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.home),
                contentDescription = "", tint = Color.Red
            )
        },
        actions = {
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription ="")
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription ="")
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription ="")
            Icon(painter = painterResource(R.drawable.ic_launcher_foreground), contentDescription ="")

        }
    )
}

@Composable
fun ScaffoldAmbForats (
    barraNavegacio: @Composable () -> Unit,
    contingut: @Composable (padding: PaddingValues) -> Unit
) {
    Scaffold(
        topBar = barraNavegacio,
        bottomBar = {
            BottomAppBar() {
                Text("soc scaffold amb forats")
            }
        }
    ) {
        padding ->
        contingut(padding)
    }
}