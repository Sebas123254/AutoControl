package com.sierracode.autocontrol.domain.calc

import com.sierracode.autocontrol.data.local.entity.GoalEntity
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.math.RoundingMode

class CurrencyConverterTest {

    @Test
    fun `ida y vuelta conserva el valor`() {
        val originalCents = 175000L // 1750.00
        val rate = BigDecimal("17.5")
        val inverseRate = BigDecimal.ONE.divide(rate, 10, RoundingMode.HALF_UP)

        // Convertir a USD
        val usdCents = CurrencyConverter.convertCents(originalCents, inverseRate)

        // Volver a MXN
        val backToMxnCents = CurrencyConverter.convertCents(usdCents, rate)

        assertEquals(originalCents, backToMxnCents)
    }

    @Test
    fun `convierte el ahorro y estimados del objetivo`() {
        val goal = GoalEntity(
            vehicleId = "vehicle",
            title = "Repair",
            estimatedCents = 100_000,
            estimatedMaxCents = 120_000,
            savedCents = 25_000
        )

        val converted = CurrencyConverter.convertGoalAmounts(goal, BigDecimal("0.5"))

        assertEquals(50_000L, converted.estimatedCents)
        assertEquals(60_000L, converted.estimatedMaxCents)
        assertEquals(12_500L, converted.savedCents)
    }

    @Test
    fun `multiplicador invalido no altera`() {
        val originalCents = 1250L
        val result = CurrencyConverter.convertCents(originalCents, BigDecimal.ZERO)
        assertEquals(originalCents, result)
    }
}