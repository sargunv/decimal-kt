package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalStringTest {

    @Test
    fun toStringPositive() {
        assertEquals("0.0000", FixedDecimal.of(0).toString())
        assertEquals("1.0000", FixedDecimal.of(1).toString())
        assertEquals("123.0000", FixedDecimal.of(123).toString())
        assertEquals("123.4567", FixedDecimal.of(123, 4567).toString())
        assertEquals("0.0001", FixedDecimal.of(0, 1).toString())
        assertEquals("0.1000", FixedDecimal.of(0, 1000).toString())
    }

    @Test
    fun toStringNegative() {
        assertEquals("-1.0000", FixedDecimal.of(-1).toString())
        assertEquals("-123.0000", FixedDecimal.of(-123).toString())
        assertEquals("-123.4567", FixedDecimal.of(-123, -4567).toString())
        assertEquals("-0.0001", FixedDecimal.of(0, -1).toString())
        assertEquals("-0.1000", FixedDecimal.of(0, -1000).toString())
    }

    @Test
    fun toStringPadding() {
        assertEquals("0.0000", FixedDecimal.of(0, 0).toString())
        assertEquals("0.0001", FixedDecimal.of(0, 1).toString())
        assertEquals("0.0010", FixedDecimal.of(0, 10).toString())
        assertEquals("0.0100", FixedDecimal.of(0, 100).toString())
        assertEquals("0.1000", FixedDecimal.of(0, 1000).toString())
        assertEquals("-0.0001", FixedDecimal.of(0, -1).toString())
        assertEquals("-0.0010", FixedDecimal.of(0, -10).toString())
        assertEquals("-0.0100", FixedDecimal.of(0, -100).toString())
        assertEquals("-0.1000", FixedDecimal.of(0, -1000).toString())
    }
}
