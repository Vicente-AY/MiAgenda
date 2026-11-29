package com.example.miagenda.UI.compose

import android.R.attr.fontWeight
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.miagenda.model.Contacto
import com.example.miagenda.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.tooling.preview.Preview
import com.example.miagenda.UI.theme.MiAgendaTheme

@Composable
fun DetalleContactoScreen(contacto: Contacto, onLlamarClick: (String) -> Unit, onEmailClick: (String) -> Unit, onEditarClick: () -> Unit, onEliminarClick: () -> Unit, onVolverClick: () -> Unit, modifier: Modifier = Modifier){

    Column(modifier = modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally){

        Text(
            text = stringResource(R.string.title_contact_detail),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp),
            color = MaterialTheme.colorScheme.onBackground
        )

        Card(
            modifier = Modifier.fillMaxWidth().heightIn(max = 300.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ){

            Column(modifier = Modifier.padding(16.dp).verticalScroll(rememberScrollState())){

                DetalleFila(stringResource(R.string.name), contacto.name)
                DetalleFila(stringResource(R.string.phone), contacto.phone)
                DetalleFila(stringResource(R.string.emailDetail), contacto.email ?: "")
                DetalleFila(stringResource(R.string.birthdateDetail), contacto.birthdate ?: "")
                DetalleFila(stringResource(R.string.cagegory), contacto.category)
                DetalleFila(stringResource(R.string.favourite), if(contacto.favorite) stringResource(R.string.is_favourite) else stringResource(R.string.not_favourite))

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = stringResource(R.string.notes), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground)

                if(!contacto.notes.isNullOrEmpty()){
                    Text(text = contacto.notes!!, color = MaterialTheme.colorScheme.onBackground)
                }
                else{
                    Text(text = stringResource(R.string.no_notes), color = MaterialTheme.colorScheme.onBackground)
                }
            }
        }

        //Botones
        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,

        ){

            Button(
                onClick = { onLlamarClick(contacto.phone)},
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = modifier
                    .widthIn(min = 100.dp)
                    .heightIn(min = 50.dp)
            ){
                Text(
                    text = stringResource(R.string.call),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Button(
                onClick = {onEmailClick(contacto.email ?: "")},
                enabled = !contacto.email.isNullOrEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                modifier = modifier
                    .widthIn(min = 100.dp)
                    .heightIn(min = 50.dp)
            ){
                Text(
                    text = stringResource(R.string.btn_email),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp));

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ){

            Button(
                onClick = onEditarClick,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = modifier
                    .widthIn(min = 100.dp)
                    .heightIn(min = 50.dp)
            ){
                Text(
                    text = stringResource(R.string.edit),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Button(
                onClick = onEliminarClick,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary),
                modifier = modifier
                    .widthIn(min = 100.dp)
                    .heightIn(min = 50.dp)
            ){
                Text(
                    text = stringResource(R.string.remove),
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

        }

        Spacer(modifier = Modifier.height(200.dp));

        Button(
            onClick = onVolverClick,
            modifier = modifier
                .widthIn(min = 100.dp)
                .heightIn(min = 50.dp)
        ){
            Text(
                text = stringResource(R.string.back),
                color = MaterialTheme.colorScheme.onBackground
            )
        }


    }

}

@Composable
private fun DetalleFila(label: String, valor: String){

    if(valor.isNotEmpty()){

        Row(modifier = Modifier.padding(vertical = 4.dp)){

            Text(text = "$label ", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onBackground);
            Text(text = valor, color = MaterialTheme.colorScheme.onBackground);

        }

    }

}

@Preview(showBackground = true)
@Composable
fun DetalleContactoScreenPreview(){

    val contacto = Contacto(
        "1",
        "Adrián Castillo",
        "7531594682",
        "ACastillo@email.com",
        true,
        "Amigos",
        "Notas de prueba",
        "15/05/1975"
    );

    MiAgendaTheme{
        DetalleContactoScreen(
            contacto = contacto,
            onLlamarClick = {},
            onEmailClick = {},
            onEditarClick = {},
            onEliminarClick = {},
            onVolverClick = {}
        );
    }


}

@Preview(showBackground = true)
@Composable
fun DetalleContactoNotaLargaScreenPreview(){

    val contacto = Contacto(
        "1",
        "Adrián Castillo",
        "7531594682",
        "ACastillo@email.com",
        true,
        "Amigos",
        "El Arboreto de Ripaille (en francés: Arboretum de Ripaille), es un arboreto de 19 hectáreas de extensión que se ubica en el interior del « domaine de Ripaille» con la « forêt de Ripaille» de 130 hectáreas, en el departamento francés de la Alta Saboya, Francia.",
        "15/05/1975"
    );

    MiAgendaTheme{
        DetalleContactoScreen(
            contacto = contacto,
            onLlamarClick = {},
            onEmailClick = {},
            onEditarClick = {},
            onEliminarClick = {},
            onVolverClick = {}
        );
    }


}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DetalleContactoScreenBlackPreview(){

    val contacto = Contacto(
        "1",
        "Adrián Castillo",
        "7531594682",
        "ACastillo@email.com",
        true,
        "Amigos",
        "Notas de prueba",
        "15/05/1975"
    );

    MiAgendaTheme{
        DetalleContactoScreen(
            contacto = contacto,
            onLlamarClick = {},
            onEmailClick = {},
            onEditarClick = {},
            onEliminarClick = {},
            onVolverClick = {}
        );
    }


}