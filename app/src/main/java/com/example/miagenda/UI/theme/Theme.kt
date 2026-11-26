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
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Color(0xFF00F0FF),
    onPrimary = Color.Black,

    background = Color.White,
    onBackground = Color.Black

);

private val DarkColors = darkColorScheme(
    primary = Color(0xFF00F0FF),
    onPrimary = Color.Black,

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
        text = "Tienes $total contactos",
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(16.dp)

    );

}

@Preview(showBackground = true)
@Composable
fun CabeceraAgendaPreview(){
    MiAgendaTheme {
        CabeceraAgenda(3);
    }

}












