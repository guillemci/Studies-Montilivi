package cat.guillemci.test

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun pantalla2(onPantallaMenu: () -> Unit) {
    Column {
        Text(
            "pantalla2",
            style = TextStyle(
                fontSize = 60.sp,
                fontWeight = FontWeight.Bold
            )
        )

        Button(onClick = onPantallaMenu) {
            Text("Anar al menú")
        }
    }
}