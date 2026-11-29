package com.example.miagenda.UI.theme

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Color(0xFF00F0FF),
    onPrimary = Color.Black,

    secondary = Color(0xFF0066FF),
    onSecondary = Color.White,

    tertiary = Color(0xFFFF0000),
    onTertiary = Color.White,

    error = Color(0xFF00BD00),
    onError = Color.White,

    surface = Color(0xFFFFA54C),
    onSurface = Color.White,



    background = Color.White,
    onBackground = Color.Black



);

private val DarkColors = darkColorScheme(
    primary = Color(0xFF560591),
    onPrimary = Color.Black,

    secondary = Color(0xFF0052CC),
    onSecondary = Color.Black,

    tertiary = Color(0xFFCC3333),
    onTertiary = Color.Black,

    error = Color(0xFF008F00),
    onError = Color.Black,

    surface = Color(0xFFB87333),
    onSurface = Color.Black,

    background = Color.Black,
    onBackground = Color.White

);

@Composable
fun MiAgendaTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit){

    MaterialTheme(colorScheme = if(darkTheme) DarkColors else LightColors, content = content)
}

@Composable
fun CabeceraAgenda(total: Int, modifier: Modifier = Modifier){

    Text(
        text = "Total contactos: $total",
        style = MaterialTheme.typography.titleMedium,
        //no pongo nada en padding para que cuadre dentro de Main Activity
        modifier = modifier.padding().semantics {heading()},
        color = MaterialTheme.colorScheme.onBackground

    );

}

@Preview(showBackground = true)
@Composable
fun CabeceraAgendaPreview(){
    MiAgendaTheme {
        CabeceraAgenda(3);
    }

}












