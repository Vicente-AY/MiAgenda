package com.example.miagenda

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.miagenda.UI.compose.ContactosScreen
import com.example.miagenda.UI.theme.MiAgendaTheme
import com.example.miagenda.model.Contacto
import junit.framework.TestCase.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.experimental.theories.suppliers.TestedOn

class ContactosScreenTest{

    @get: Rule
    val composeRule = createComposeRule();

    @Test
    fun conContactos_muestraNombres(){

        val lista = listOf(
            Contacto(id = "1", name = "Antonia", phone = "987654321"),
            Contacto(id = "2", name = "Antonio", phone = "358214895")
        )

        composeRule.setContent {
            MiAgendaTheme{
                ContactosScreen(contactos = lista, isLoading = false, onContactoClick = {}, onContactoLongClick = {})
            }
        }

        composeRule.onNodeWithText("Antonia").assertIsDisplayed()

    }

    @Test
    fun listaVacia_muestraMensaje(){

        composeRule.setContent {
            MiAgendaTheme{
                ContactosScreen(contactos = listOf(), isLoading = false, onContactoClick = {}, onContactoLongClick = {})
            }
        }

        composeRule.onNodeWithText("Sin contactos").assertIsDisplayed()

    }

    @Test
    fun clickEnContacto_invocaCallback(){

        val lista = listOf(
            Contacto(id = "1", name = "Antonia", phone = "987654321"),
            Contacto(id = "2", name = "Antonio", phone = "358214895")
        )

        var contactoPulsado: Contacto? = null;

        composeRule.setContent {
            MiAgendaTheme{
                ContactosScreen(contactos = lista, isLoading = false, onContactoClick = {contactoPulsado = it}, onContactoLongClick = {contactoPulsado = it})
            }
        }

        composeRule.onNodeWithText("Antonia").performClick()
        assertEquals(lista.first(), contactoPulsado)
        composeRule.onNodeWithText("Antonio").performClick()
        assertEquals(lista.last(), contactoPulsado)
    }

}