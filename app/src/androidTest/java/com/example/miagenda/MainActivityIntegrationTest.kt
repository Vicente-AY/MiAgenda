package com.example.miagenda

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.performTouchInput
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.miagenda.UI.MainActivity
import org.jetbrains.annotations.TestOnly
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.compose.ui.test.longClick
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withHint
import androidx.test.espresso.matcher.ViewMatchers.withText
import org.hamcrest.Matchers.allOf
import androidx.test.espresso.Espresso.onData
import org.hamcrest.Matchers.anything
import androidx.test.espresso.matcher.RootMatchers.isDialog

@RunWith(AndroidJUnit4::class)
class MainActivityIntegrationTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>();

    @Test
    fun testAñadirYEliminarContacto(){

        val nombre = "Simeon Alonso Beltran";
        val telefono = "123456789";

        onView(allOf(withId(R.id.addContact)))
            .perform(click());

        onView(allOf(withId(R.id.name_input)))
            .perform(typeText(nombre), closeSoftKeyboard());
        onView(allOf(withId(R.id.phone_input)))
            .perform(typeText(telefono), closeSoftKeyboard());
        onView(withId(R.id.btnAccept)).perform(click())

        composeRule.waitUntil(timeoutMillis = 5000){
            composeRule.onAllNodesWithText(nombre).fetchSemanticsNodes().isNotEmpty()}
        composeRule.onNodeWithText(nombre, useUnmergedTree = true).assertIsDisplayed();

        composeRule.onNodeWithText(nombre, useUnmergedTree = true).performTouchInput { longClick() }

        onView(withText("Eliminar Contacto"))
            .inRoot(isDialog())
            .check(matches(isDisplayed()))
            .perform(click())

        onView(withText(R.string.btn_delete))
            .inRoot(isDialog())
            .check(matches(isDisplayed()))
            .perform(click())

        composeRule.waitUntil(timeoutMillis = 5000){
            //mal para corregir
            composeRule.onAllNodesWithText(nombre).fetchSemanticsNodes().isNotEmpty()
        }

        composeRule.onNodeWithText(nombre).assertDoesNotExist();

    }


}