package cat.guillemci.test

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object Pantalla1

@Serializable
object Pantalla2

@Serializable
object DestiPantallaMenu


@Preview(showBackground = true)
@Composable
fun test() {
    HostNavegacio()
}


@Composable
fun HostNavegacio() {

    val controladorNavegacio = rememberNavController()

    NavHost(
        navController = controladorNavegacio,
        startDestination = Pantalla2
    ) {

        composable<Pantalla2> {
            pantalla2(
                onPantallaMenu = {
                    controladorNavegacio.navigate(DestiPantallaMenu)
                }
            )
        }

        composable<DestiPantallaMenu> {
            PantallaMenu(
                onClickPantalla1 = {
                    controladorNavegacio.navigate(Pantalla1)
                },
                onClickPantalla2 = {
                    controladorNavegacio.navigate(Pantalla2)
                }
            )
        }

        composable<Pantalla1> {
            pantalla1()
        }
    }
}