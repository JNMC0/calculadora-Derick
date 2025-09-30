package mx.edu.utez.uii_t1_moralescardenasjorge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.components.Boton
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.components.BotonCalcu
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.components.MostrarImagen
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.components.TextoEditable
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.components.Titulo
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.theme.UII_T1_MoralesCardenasJorgeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UII_T1_MoralesCardenasJorgeTheme {
    calcuScreen()
            }
        }
    }
}
//aqui generamos la pantalla principal uwu
@Composable
fun HomeScreen(){
    var nombre = remember { mutableStateOf("") }
    var saludo = remember { mutableStateOf("") }
    var imagen = remember { mutableStateOf(R.drawable.cat) }

    //
    Column  (
        verticalArrangement = Arrangement.spacedBy(20.dp),
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)


    ){
        Titulo("Bienvenido a mi app")
        MostrarImagen(imagen.value,"la forma de vida definitiva")
        TextoEditable("Ingrese un nombre",nombre)
        //requiere un onclick button
        Boton("saludar personalizado", varnombre = nombre, varsaludo = saludo)
        if(saludo.value.isNotEmpty()){
            imagen.value=R.drawable.perfeccion
            Text(text = saludo.value)
        }

    }


}

@Composable
fun calcuScreen(){
    var n1 =remember {mutableStateOf("")}
    var n2 = remember {mutableStateOf("")}
    var res = remember { mutableStateOf(0.0) }
    Column (
        verticalArrangement = Arrangement.spacedBy(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)

    ){
        TextoEditable("Ingrese numero 1",n1)
        TextoEditable("Ingrese numero 2",n2)
        Row {

            BotonCalcu("+",n1,n2,res, "Suma")
            BotonCalcu("-",n1,n2,res, "Resta")
            BotonCalcu("/",n1,n2,res, "Division")
            BotonCalcu("Raiz",n1,n2,res, "Raiz")
        }
        Row {
            BotonCalcu("*",n1,n2,res, "Multiplicacion")
            BotonCalcu("^",n1,n2,res, "Potencia")
            BotonCalcu("Mod",n1,n2,res, "Modulo")
        }

Titulo("el resultado es: ${res.value}")
    }
}


@Preview (showBackground = true)
@Composable
fun previewHomeScreen(){
    UII_T1_MoralesCardenasJorgeTheme {
        calcuScreen()
    }
}