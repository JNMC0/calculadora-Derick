package mx.edu.utez.uii_t1_moralescardenasjorge.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import kotlin.math.pow
import kotlin.math.sqrt

@Composable
fun BotonCalcu(texto : String,n1: MutableState<String>,n2 : MutableState<String>, res : MutableState<Double>,operacion: String){
    var n1 by n1
    var n2 by n2
    var res by res
    Button(onClick = {
        if(operacion=="Suma"){
            res = n1.toString().toDouble() + n2.toString().toDouble()
        }
        if(operacion=="Resta"){
            res = n1.toString().toDouble() - n2.toString().toDouble()
        }
        if(operacion=="Multiplicacion"){
            res = n1.toString().toDouble() * n2.toString().toDouble()
        }
        if(operacion=="Division"){
            res = n1.toString().toDouble() / n2.toString().toDouble()
        }
        if(operacion=="Potencia"){
            res = n1.toString().toDouble().pow(n2.toString().toDouble())
        }
        if(operacion=="Raiz"){
            res = sqrt(res)
        }
        if(operacion == "Modulo"){
            res = n1.toString().toDouble().rem(n2.toString().toDouble())
        }
    },
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.Red
        )
    ) {
        Text(text = texto)
    }

}
