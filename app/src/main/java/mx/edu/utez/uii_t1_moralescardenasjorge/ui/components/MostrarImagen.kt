package mx.edu.utez.uii_t1_moralescardenasjorge.ui.components

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource

@Composable
fun MostrarImagen(Imagen : Int, desc : String){
   Image(
       painter = painterResource(Imagen),
       contentDescription = desc,
       alignment = Alignment.Center,
       contentScale = ContentScale.Fit

   )
}