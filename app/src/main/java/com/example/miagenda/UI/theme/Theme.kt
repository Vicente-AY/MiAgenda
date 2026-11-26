package com.example.miagenda.UI.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

class Theme {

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


}












