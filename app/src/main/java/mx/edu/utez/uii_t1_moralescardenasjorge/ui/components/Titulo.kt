package mx.edu.utez.uii_t1_moralescardenasjorge.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import mx.edu.utez.uii_t1_moralescardenasjorge.ui.theme.UII_T1_MoralesCardenasJorgeTheme

@Composable
fun Titulo(titulo : String ){
    //tipo de componente text requiere la propiedad texto
    Text(
        text = titulo,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Magenta

    )

}

@Preview(showBackground = true)
@Composable
fun PreviewTitulo(){
    UII_T1_MoralesCardenasJorgeTheme {
        Titulo("Bienvenido a utez")
    }
}