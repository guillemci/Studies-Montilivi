package cat.guillemci.introducci_acompose_2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.guillemci.introducci_acompose_2.ui.theme.Pissarra
import cat.guillemci.introducci_acompose_2.ui.theme.Taronja

@Composable
fun BotoReutilitzable(modifier: Modifier, text : String, tamanyFont : Int, paddingContingut : Int = 0)
{
    Button(onClick = {}, modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = Taronja,
            contentColor = Pissarra
        ),
        contentPadding = PaddingValues(horizontal = paddingContingut.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(text, modifier = Modifier,
            fontSize = tamanyFont.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun TextFieldDetallat(
    modifier: Modifier = Modifier,
    nomTitol: String,
    valorExtern: String,
    onCanvi: (String) -> Unit
) {
    Column(modifier = modifier) {
        Text(text = "paraula", color = Color.White)
        TextField(
            value = valorExtern,
            onValueChange = onCanvi
        )
    }
}