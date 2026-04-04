package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalPlusTest {

    @Test
    fun plusWithByte() {
        assertEquals("5".toFixedDecimal(), "2".toFixedDecimal() + 3.toByte())
        assertEquals("-1".toFixedDecimal(), "-4".toFixedDecimal() + 3.toByte())
        assertEquals("5.25".toFixedDecimal(), "0.25".toFixedDecimal() + 5.toByte())
    }

    @Test
    fun plusWithShort() {
        assertEquals("15".toFixedDecimal(), "10".toFixedDecimal() + 5.toShort())
        assertEquals("-5".toFixedDecimal(), "-10".toFixedDecimal() + 5.toShort())
        assertEquals("12.3456".toFixedDecimal(), "7.3456".toFixedDecimal() + 5.toShort())
    }

    @Test
    fun plusWithInt() {
        assertEquals("10".toFixedDecimal(), "3".toFixedDecimal() + 7)
        assertEquals("-2".toFixedDecimal(), "-9".toFixedDecimal() + 7)
        assertEquals("5.5".toFixedDecimal(), "0.5".toFixedDecimal() + 5)
    }

    @Test
    fun plusWithLong() {
        assertEquals("1000".toFixedDecimal(), "500".toFixedDecimal() + 500L)
        assertEquals("0".toFixedDecimal(), "-500".toFixedDecimal() + 500L)
        assertEquals("1000.25".toFixedDecimal(), "500.25".toFixedDecimal() + 500L)
    }

    @Test
    fun plusWithFixedDecimal() {
        assertEquals("5".toFixedDecimal(), "2".toFixedDecimal() + "3".toFixedDecimal())
        assertEquals("-1".toFixedDecimal(), "-4".toFixedDecimal() + "3".toFixedDecimal())
        assertEquals("0.75".toFixedDecimal(), "0.25".toFixedDecimal() + "0.5".toFixedDecimal())
        assertEquals(
            "10.1234".toFixedDecimal(),
            "5.2345".toFixedDecimal() + "4.8889".toFixedDecimal(),
        )
    }

    @Test
    fun plusWithFractionalCarry() {
        assertEquals("1".toFixedDecimal(), "0.5".toFixedDecimal() + "0.5".toFixedDecimal())
        assertEquals("2.0001".toFixedDecimal(), "1.5001".toFixedDecimal() + "0.5".toFixedDecimal())
        assertEquals(
            "1.0001".toFixedDecimal(),
            "0.9999".toFixedDecimal() + "0.0002".toFixedDecimal(),
        )
    }

    @Test
    fun plusWithNegativeNumbers() {
        assertEquals("-1".toFixedDecimal(), "-5".toFixedDecimal() + "4".toFixedDecimal())
        assertEquals("-2.5".toFixedDecimal(), "-5".toFixedDecimal() + "2.5".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), "-3.5".toFixedDecimal() + "3.5".toFixedDecimal())
    }

    @Test
    fun plusWithZero() {
        assertEquals("5".toFixedDecimal(), "5".toFixedDecimal() + "0".toFixedDecimal())
        assertEquals("0.1234".toFixedDecimal(), "0".toFixedDecimal() + "0.1234".toFixedDecimal())
        assertEquals("-3.4567".toFixedDecimal(), "-3.4567".toFixedDecimal() + "0".toFixedDecimal())
    }

    @Test
    fun inversePlusWithByte() {
        assertEquals("5".toFixedDecimal(), 3.toByte() + "2".toFixedDecimal())
        assertEquals("-1".toFixedDecimal(), 3.toByte() + "-4".toFixedDecimal())
        assertEquals("5.25".toFixedDecimal(), 5.toByte() + "0.25".toFixedDecimal())
    }

    @Test
    fun inversePlusWithShort() {
        assertEquals("15".toFixedDecimal(), 5.toShort() + "10".toFixedDecimal())
        assertEquals("-5".toFixedDecimal(), 5.toShort() + "-10".toFixedDecimal())
        assertEquals("7.3456".toFixedDecimal(), 5.toShort() + "2.3456".toFixedDecimal())
    }

    @Test
    fun inversePlusWithInt() {
        assertEquals("10".toFixedDecimal(), 7 + "3".toFixedDecimal())
        assertEquals("-2".toFixedDecimal(), 7 + "-9".toFixedDecimal())
        assertEquals("5.5".toFixedDecimal(), 5 + "0.5".toFixedDecimal())
    }

    @Test
    fun inversePlusWithLong() {
        assertEquals("1000".toFixedDecimal(), 500L + "500".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), 500L + "-500".toFixedDecimal())
        assertEquals("500.25".toFixedDecimal(), 500L + "0.25".toFixedDecimal())
    }

    @Test
    fun plusWithFloat() {
        assertEquals(5.5, "2".toFixedDecimal() + 3.5f)
        assertEquals(-0.5, "-4".toFixedDecimal() + 3.5f)
        assertEquals(5.75, "0.25".toFixedDecimal() + 5.5f)
    }

    @Test
    fun plusWithDouble() {
        assertEquals(5.75, "2".toFixedDecimal() + 3.75)
        assertEquals(-0.25, "-4".toFixedDecimal() + 3.75)
        assertEquals(5.8, "0.25".toFixedDecimal() + 5.55)
    }

    @Test
    fun inversePlusWithFloat() {
        assertEquals(5.5, 3.5f + "2".toFixedDecimal())
        assertEquals(-0.5, 3.5f + "-4".toFixedDecimal())
        assertEquals(5.75, 5.5f + "0.25".toFixedDecimal())
    }

    @Test
    fun inversePlusWithDouble() {
        assertEquals(5.75, 3.75 + "2".toFixedDecimal())
        assertEquals(-0.25, 3.75 + "-4".toFixedDecimal())
        assertEquals(5.8, 5.55 + "0.25".toFixedDecimal())
    }
}
