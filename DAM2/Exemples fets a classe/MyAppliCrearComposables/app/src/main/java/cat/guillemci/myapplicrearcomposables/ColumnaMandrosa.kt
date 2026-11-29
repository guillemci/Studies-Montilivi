package cat.guillemci.myapplicrearcomposables

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cat.guillemci.myapplicrearcomposables.model.Planeta

@Composable
fun ElementPlaneta(
    //data class que conte dades per a la variable
    planeta: Planeta,
    //VALOR QUE REP D'UNA COMPROVACIO EXTERNA
    estatSeleccionat: Boolean,
    //LAMBDA QUE NO REP NI RETORNA RES PERO QUE CONTE UN CODI
    //SERA USAT PER EL ONCLICK
    quanClica: () -> Unit,
    //MODIFIER QUE REP UNA INTERFICIE MODIFIER EXTERNAMENT, O PER DEFECTE
    //MODIFIER VUIT
    modifier: Modifier = Modifier
) {
    Text(
        text = planeta.nom,
        fontSize = 24.sp,
        textAlign = TextAlign.Center,
        modifier = modifier
            .fillMaxWidth()
            .background(
                //en cas de que es detecti que esta clickat (proces que es determina a traves de hoisting)
                //canviara el color o no
                if (estatSeleccionat) Color.Yellow
                else Color.Transparent
            )
            .padding(4.dp)
            .background(planeta.color)
            .padding(8.dp)
            //determina que el objecte es clickable i per tant, el que fara quan es clicki
            .clickable(onClick = quanClica)
    )
}

@Composable
fun pantallaDePlanetes(
    //permet pasar una llista d'un objecte a escriure
    planetes: List<Planeta>,
    //permet rebre un modificador de forma externa per a la lazy column
    modifier: Modifier = Modifier
) {
    //permet detactar un canvi a la variable per recomposar
    //remember permet guardar estat despres del recompose, sino es posaria a 0
    //s'usa by per estalviar el us de .value, no canvia el comportament
    //recompose nomes s'actualitzara quan detecti canvi a .value i no a nivells mes baixos com
    //.value.valor
    //totom que usi .value sera recomposat
    var indexSeleccionat: Int? by remember {
        mutableStateOf(null)
    }

    //serveix per crear una columna que, els elements que si possin, quan no suguin visibles per pantalla
    //no es renderitzin, nomes quan es tiri cap enbaix o costat, en cas de lazycolumn enbaix
    //lazycolumn the un scope propi
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        //serveix per afegir padding interior
        contentPadding = PaddingValues(8.dp)
    ) {
        //serviex com un foreach amb la capacitat
        //de registrar els elements a crear, perque els pugui disposar correctament
        //quan lazy column o necesiti
        items(planetes) { planeta ->
            ElementPlaneta(
                planeta = planeta,
                //estat que es pot arribar a actualitzar de forma mutable depenent del valor
                //que revi des de var indexSeleccionat, en cas de que revi un canvi, tornara a
                //recomposar-se
                estatSeleccionat =
                    planeta.planetaId == indexSeleccionat,
                //funciona que determina el funcionament intern que tindra el boto quan s'el cliqui
                //fa us del lloc on s'ha declarat (closing), perque un cop dints la funcio
                //tingui la capacitat d'afectar-ne externament els components, aixo es hoisting
                //tenicament ja que l'estat es manté en un nivell superior i el fill rep les dades i
                // els callbacks necessaris.
                quanClica = {
                    // permet actualitzar el indexSeleccionat dints el fill, en cas de que ja estiguis
                    //seleccionat el pasa a null, cosa que quan s'actualitzi el valor del remember
                    //externament gracies a que s'ha cridat "indexseleccionat"
                    //tornara a mirar les condicions de cada funcio i veura que null != planeta
                    //per tant el deixara de selaccionar
                    //en cas contrari de que no estigues seleccionat
                    //es crida planeta.planetaId i fa el mateix cosa que comporta a que la condicio definida externament
                    //sigui true
                    //i ja
                    indexSeleccionat =
                        if (indexSeleccionat == planeta.planetaId) {
                            null
                        } else {
                            planeta.planetaId
                        }
                }
            )
        }
    }
}

@Preview
@Composable
fun planetes() {
    pantallaDePlanetes(planetes)
}