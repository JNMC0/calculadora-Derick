package mx.edu.utez.uii_t1_moralescardenasjorge.ui.components

import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.theme.UII_T1_MoralesCardenasJorgeTheme

@Composable
fun TextoEditable(pista : String, variable : MutableState<String> ){
    var variable by variable
    TextField(
        value = variable,
        onValueChange = {variable = it },
        placeholder = { Text(text = pista) }
    )
}
@Preview(showBackground = true)
@Composable
fun previeTextoEditable(){
    var x = remember { mutableStateOf("") }
    UII_T1_MoralesCardenasJorgeTheme {
        TextoEditable("ingrese algo",x)
    }
}