package com.capitansolnan.fitnessapp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.capitansolnan.fitnessapp.ui.screen.WeightTrackingScreen
import com.capitansolnan.fitnessapp.ui.theme.FitnessAppTheme
import org.junit.Rule
import org.junit.Test

class WeightTrackingIntegrationTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun guardarPes_actualitzaIMC() {
        composeRule.setContent {
            FitnessAppTheme {
                WeightTrackingScreen(
                    pesActual = 70.0,
                    pesObjectiu = 60.0,
                    alçada = 170
                )
            }
        }

        // Introduir el nou pes al camp de text
        composeRule.onNode(hasSetTextAction())
            .performTextReplacement("80")

        // Clicar el botó "Guardar pes"
        composeRule.onNodeWithText("Guardar pes")
            .performClick()

        // Verificar que l'IMC recalculat es mostra (27.68)
        composeRule.onNodeWithText("27.68")
            .assertIsDisplayed()
    }
}
