package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalPartsTest {

    @Test
    fun integerPart_positiveWholeNumbers() {
        assertEquals(0L, FixedDecimal.of(0).integerPart)
        assertEquals(42L, FixedDecimal.of(42).integerPart)
        assertEquals(123L, FixedDecimal.of(123).integerPart)
        assertEquals(
            Long.MAX_VALUE / FixedDecimal.SCALE,
            FixedDecimal.of(Long.MAX_VALUE / FixedDecimal.SCALE).integerPart,
        )
    }

    @Test
    fun integerPart_negativeWholeNumbers() {
        assertEquals(0L, FixedDecimal.of(0).integerPart)
        assertEquals(-42L, FixedDecimal.of(-42).integerPart)
        assertEquals(-123L, FixedDecimal.of(-123).integerPart)
        assertEquals(
            Long.MIN_VALUE / FixedDecimal.SCALE,
            FixedDecimal.of(Long.MIN_VALUE / FixedDecimal.SCALE).integerPart,
        )
    }

    @Test
    fun integerPart_positiveDecimalNumbers() {
        assertEquals(0L, FixedDecimal.of(0, 5000).integerPart)
        assertEquals(42L, FixedDecimal.of(42, 1234).integerPart)
        assertEquals(123L, FixedDecimal.of(123, 9999).integerPart)
        assertEquals(999L, FixedDecimal.of(999, 1).integerPart)
    }

    @Test
    fun integerPart_negativeDecimalNumbers() {
        assertEquals(0L, FixedDecimal.of(0, -5000).integerPart)
        assertEquals(-42L, FixedDecimal.of(-42, -1234).integerPart)
        assertEquals(-123L, FixedDecimal.of(-123, -9999).integerPart)
        assertEquals(-999L, FixedDecimal.of(-999, -1).integerPart)
    }

    @Test
    fun fractionalPart_positiveWholeNumbers() {
        assertEquals(0, FixedDecimal.of(0).fractionalPart)
        assertEquals(0, FixedDecimal.of(42).fractionalPart)
        assertEquals(0, FixedDecimal.of(123).fractionalPart)
    }

    @Test
    fun fractionalPart_negativeWholeNumbers() {
        assertEquals(0, FixedDecimal.of(-42).fractionalPart)
        assertEquals(0, FixedDecimal.of(-123).fractionalPart)
    }

    @Test
    fun fractionalPart_positiveDecimalNumbers() {
        assertEquals(5000, FixedDecimal.of(0, 5000).fractionalPart)
        assertEquals(1234, FixedDecimal.of(42, 1234).fractionalPart)
        assertEquals(9999, FixedDecimal.of(123, 9999).fractionalPart)
        assertEquals(1, FixedDecimal.of(999, 1).fractionalPart)
        assertEquals(2500, FixedDecimal.of(5, 2500).fractionalPart)
    }

    @Test
    fun fractionalPart_negativeDecimalNumbers() {
        assertEquals(-5000, FixedDecimal.of(0, -5000).fractionalPart)
        assertEquals(-1234, FixedDecimal.of(-42, -1234).fractionalPart)
        assertEquals(-9999, FixedDecimal.of(-123, -9999).fractionalPart)
        assertEquals(-1, FixedDecimal.of(-999, -1).fractionalPart)
        assertEquals(-2500, FixedDecimal.of(-5, -2500).fractionalPart)
    }

    @Test
    fun sign() {
        assertEquals(0, FixedDecimal.of(0).sign)
        assertEquals(1, FixedDecimal.of(42).sign)
        assertEquals(-1, FixedDecimal.of(-42).sign)
        assertEquals(1, FixedDecimal.of(0, 1234).sign)
        assertEquals(-1, FixedDecimal.of(0, -1234).sign)
    }

    @Test
    fun absoluteValue() {
        assertEquals(FixedDecimal.of(42), FixedDecimal.of(42).absoluteValue)
        assertEquals(FixedDecimal.of(42), FixedDecimal.of(-42).absoluteValue)
        assertEquals(FixedDecimal.of(0, 1234), FixedDecimal.of(0, 1234).absoluteValue)
        assertEquals(FixedDecimal.of(0, 1234), FixedDecimal.of(0, -1234).absoluteValue)
        assertEquals(FixedDecimal.of(0), FixedDecimal.of(0).absoluteValue)
    }
}
