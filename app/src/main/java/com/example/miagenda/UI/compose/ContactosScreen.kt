package com.example.miagenda.UI.compose

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.miagenda.UI.theme.MiAgendaTheme
import com.example.miagenda.model.Contacto
import androidx.compose.material3.MaterialTheme

@Composable
fun ContactosRoute(contactos: List<Contacto>, isLoading: Boolean, onContactoClick: (Contacto) -> Unit, onContactoLongClick: (Contacto) -> Unit, modifier: Modifier = Modifier){

    ContactosScreen(contactos, isLoading, onContactoClick, onContactoLongClick, modifier);

}

@Composable
fun ContactosScreen(contactos: List<Contacto>, isLoading: Boolean, onContactoClick: (Contacto) -> Unit, onContactoLongClick: (Contacto) -> Unit ,modifier: Modifier = Modifier){

    Box(modifier = modifier.fillMaxSize()){
        when{
            isLoading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            contactos.isEmpty() -> {

                Text(
                    text = "Sin contactos",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            else -> {

                LazyColumn(modifier = modifier.fillMaxSize()){

                    items(items = contactos, key = {it.id}){
                        contacto -> ContactoItem(contacto = contacto, onClick = onContactoClick, onLongClick = onContactoLongClick)
                    }
                }

            }
        }
    }



}

@Preview(showBackground = true)
@Composable
fun ContactosScreenPreview(){

    val lista = listOf(
        Contacto("1", "Nerea Villa", "456789321"),
        Contacto("2", "Karim Paez", "789451236"),
        Contacto("3", "Lucía Fernández", "673829145"),
        Contacto("4", "Javier Sánchez", "491728356"),
        Contacto("5", "Paula Romero", "728394615"),
        Contacto("6", "Daniel García", "635182947"),
        Contacto("7", "Marta López", "814293567"),
        Contacto("8", "Alejandro Torres", "392817465"),
        Contacto("9", "Elena Navarro", "957321684"),
        Contacto("10", "Hugo Martínez", "246815739"),
        Contacto("11", "Carlos Martín", "582341967"),
        Contacto("12", "Rosana Jiménez", "159487362")
    )

    MiAgendaTheme{
        ContactosScreen(lista, false, onContactoClick = {}, onContactoLongClick = {})
    }

}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ContactosScreenBlackPreview(){

    val lista = listOf(
        Contacto("1", "Adrián Castillo", "583729416"),
        Contacto("2", "Claudia Morales", "692481357"),
        Contacto("3", "Marcos Jiménez", "471936825"),
        Contacto("4", "Sara Domínguez", "825174693"),
        Contacto("5", "Álvaro Ruiz", "314867529"),
        Contacto("6", "Irene Molina", "769325184"),
        Contacto("7", "Pablo Serrano", "938216475"),
        Contacto("8", "Andrea Gil", "256493817"),
        Contacto("9", "Diego Ortega", "647182935"),
        Contacto("10", "Carmen Reyes", "891537264"),
        Contacto("11", "Rubén Vega", "425769138"),
        Contacto("12", "Natalia Campos", "713854296")
    )

    MiAgendaTheme{
        ContactosScreen(lista, false, onContactoClick = {}, onContactoLongClick = {})
    }

}

@Preview(showBackground = true)
@Composable
fun ContactosLoadingPreview(){

    val lista = listOf(
        Contacto("1", "a", "1")
    )

    MiAgendaTheme{
        ContactosScreen(lista, true, onContactoClick = {}, onContactoLongClick = {})
    }

}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ContactosLoadingBlackPreview(){

    val lista = listOf(
        Contacto("1", "a", "1")
    )

    MiAgendaTheme{
        ContactosScreen(lista, true, onContactoClick = {}, onContactoLongClick = {})
    }

}

@Preview(showBackground = true)
@Composable
fun SinContactosPreview(){

    val lista = mutableListOf<Contacto>();

    MiAgendaTheme{
        ContactosScreen(lista, false, onContactoClick = {}, onContactoLongClick = {})
    }

}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun SinContactosBlackPreview(){

    val lista = mutableListOf<Contacto>();

    MiAgendaTheme{
        ContactosScreen(lista, false, onContactoClick = {}, onContactoLongClick = {})
    }

}