package com.example.miagenda.UI.compose

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miagenda.UI.theme.MiAgendaTheme
import com.example.miagenda.model.Contacto
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics

@Composable
fun ContactoItem(contacto: Contacto, onClick: (Contacto) -> Unit, onLongClick: (Contacto) -> Unit, modifier: Modifier = Modifier) {

    Row(modifier
        .fillMaxWidth()
        .heightIn(min = 48.dp)
        .combinedClickable(
            onClick = { onClick(contacto) },
            onLongClick = { onLongClick(contacto) }
        )
        .semantics(mergeDescendants = true) {}
        .padding(16.dp)) {

        Box(
            Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
                .clearAndSetSemantics {},
            contentAlignment = Alignment.Center){

            Text(
                text = contacto.name.first().toString(),
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column {

            Text(
                text = contacto.name,
                style = MaterialTheme.typography.bodyLarge,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onBackground,
            );

            Text(
                text = contacto.phone,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            );

        }
    }

}

@Preview(showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ContactoItemPreview(){

    val contacto = Contacto(
        name = "Julian",
        phone = "123456789"
    );

    MiAgendaTheme {
        ContactoItem(contacto, {}, {})
    }

}

@Preview(showBackground = true)
@Composable
fun ContactoLargoItemPreview(){

    val contacto = Contacto(
        name = "Hubert Maria Blaine Wolfeschlegelsteinhausenbergerdorff Garrogerrikaaetxebarria de todos los santos",
        phone = "987654321"
    );

    MiAgendaTheme {
        ContactoItem(contacto, {}, {})
    }

}
