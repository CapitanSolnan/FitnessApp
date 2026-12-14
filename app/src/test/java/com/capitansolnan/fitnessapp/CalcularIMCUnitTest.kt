package com.capitansolnan.fitnessapp

import com.capitansolnan.fitnessapp.tools.CalcularIMC
import org.junit.Assert.assertEquals
import org.junit.Test

class CalcularIMCUnitTest {

    @Test
    fun calcularIMC_pes70Alcada170_retorna2422() {
        val pes = 70.0
        val alcada = 170
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(24.22, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pes85Alcada180_retorna2623() {
        val pes = 85.0
        val alcada = 180
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(26.23, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pes0Alcada170_retorna0() {
        val pes = 0.0
        val alcada = 170
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pes70Alcada0_retorna0() {
        val pes = 70.0
        val alcada = 0
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.01)
    }

    @Test
    fun calcularIMC_pesNegatiu_retorna0() {
        val pes = -70.0
        val alcada = 170
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.01)
    }

    @Test
    fun calcularIMC_alcadaNegativa_retorna0() {
        val pes = 70.0
        val alcada = -170
        val resultat = CalcularIMC.calcularIMC(pes, alcada)
        assertEquals(0.0, resultat, 0.01)
    }
}
