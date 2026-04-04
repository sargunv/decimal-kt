package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalMinusTest {

    @Test
    fun minusWithByte() {
        assertEquals("-1".toFixedDecimal(), "2".toFixedDecimal() - 3.toByte())
        assertEquals("-7".toFixedDecimal(), "-4".toFixedDecimal() - 3.toByte())
        assertEquals("-4.75".toFixedDecimal(), "0.25".toFixedDecimal() - 5.toByte())
    }

    @Test
    fun minusWithShort() {
        assertEquals("5".toFixedDecimal(), "10".toFixedDecimal() - 5.toShort())
        assertEquals("-15".toFixedDecimal(), "-10".toFixedDecimal() - 5.toShort())
        assertEquals("2.3456".toFixedDecimal(), "7.3456".toFixedDecimal() - 5.toShort())
    }

    @Test
    fun minusWithInt() {
        assertEquals("-4".toFixedDecimal(), "3".toFixedDecimal() - 7)
        assertEquals("-16".toFixedDecimal(), "-9".toFixedDecimal() - 7)
        assertEquals("-4.5".toFixedDecimal(), "0.5".toFixedDecimal() - 5)
    }

    @Test
    fun minusWithLong() {
        assertEquals("0".toFixedDecimal(), "500".toFixedDecimal() - 500L)
        assertEquals("-1000".toFixedDecimal(), "-500".toFixedDecimal() - 500L)
        assertEquals("0.25".toFixedDecimal(), "500.25".toFixedDecimal() - 500L)
    }

    @Test
    fun minusWithFixedDecimal() {
        assertEquals("-1".toFixedDecimal(), "2".toFixedDecimal() - "3".toFixedDecimal())
        assertEquals("-7".toFixedDecimal(), "-4".toFixedDecimal() - "3".toFixedDecimal())
        assertEquals("-0.25".toFixedDecimal(), "0.25".toFixedDecimal() - "0.5".toFixedDecimal())
        assertEquals(
            "0.3456".toFixedDecimal(),
            "5.2345".toFixedDecimal() - "4.8889".toFixedDecimal(),
        )
    }

    @Test
    fun minusWithFractionalBorrow() {
        assertEquals("0".toFixedDecimal(), "0.5".toFixedDecimal() - "0.5".toFixedDecimal())
        assertEquals("1.0001".toFixedDecimal(), "1.5001".toFixedDecimal() - "0.5".toFixedDecimal())
        assertEquals(
            "0.9997".toFixedDecimal(),
            "0.9999".toFixedDecimal() - "0.0002".toFixedDecimal(),
        )
    }

    @Test
    fun minusWithNegativeNumbers() {
        assertEquals("-9".toFixedDecimal(), "-5".toFixedDecimal() - "4".toFixedDecimal())
        assertEquals("-7.5".toFixedDecimal(), "-5".toFixedDecimal() - "2.5".toFixedDecimal())
        assertEquals("-7".toFixedDecimal(), "-3.5".toFixedDecimal() - "3.5".toFixedDecimal())
    }

    @Test
    fun minusWithZero() {
        assertEquals("5".toFixedDecimal(), "5".toFixedDecimal() - "0".toFixedDecimal())
        assertEquals("-0.1234".toFixedDecimal(), "0".toFixedDecimal() - "0.1234".toFixedDecimal())
        assertEquals("-3.4567".toFixedDecimal(), "-3.4567".toFixedDecimal() - "0".toFixedDecimal())
    }

    @Test
    fun inverseMinusWithByte() {
        assertEquals("1".toFixedDecimal(), 3.toByte() - "2".toFixedDecimal())
        assertEquals("7".toFixedDecimal(), 3.toByte() - "-4".toFixedDecimal())
        assertEquals("4.75".toFixedDecimal(), 5.toByte() - "0.25".toFixedDecimal())
    }

    @Test
    fun inverseMinusWithShort() {
        assertEquals("-5".toFixedDecimal(), 5.toShort() - "10".toFixedDecimal())
        assertEquals("15".toFixedDecimal(), 5.toShort() - "-10".toFixedDecimal())
        assertEquals("2.6544".toFixedDecimal(), 5.toShort() - "2.3456".toFixedDecimal())
    }

    @Test
    fun inverseMinusWithInt() {
        assertEquals("4".toFixedDecimal(), 7 - "3".toFixedDecimal())
        assertEquals("16".toFixedDecimal(), 7 - "-9".toFixedDecimal())
        assertEquals("4.5".toFixedDecimal(), 5 - "0.5".toFixedDecimal())
    }

    @Test
    fun inverseMinusWithLong() {
        assertEquals("0".toFixedDecimal(), 500L - "500".toFixedDecimal())
        assertEquals("1000".toFixedDecimal(), 500L - "-500".toFixedDecimal())
        assertEquals("499.75".toFixedDecimal(), 500L - "0.25".toFixedDecimal())
    }

    @Test
    fun minusWithFloat() {
        assertEquals(-1.5, "2".toFixedDecimal() - 3.5f)
        assertEquals(-7.5, "-4".toFixedDecimal() - 3.5f)
        assertEquals(-5.25, "0.25".toFixedDecimal() - 5.5f)
    }

    @Test
    fun minusWithDouble() {
        assertEquals(-1.75, "2".toFixedDecimal() - 3.75)
        assertEquals(-7.75, "-4".toFixedDecimal() - 3.75)
        assertEquals(-5.3, "0.25".toFixedDecimal() - 5.55)
    }

    @Test
    fun inverseMinusWithFloat() {
        assertEquals(1.5, 3.5f - "2".toFixedDecimal())
        assertEquals(7.5, 3.5f - "-4".toFixedDecimal())
        assertEquals(5.25, 5.5f - "0.25".toFixedDecimal())
    }

    @Test
    fun inverseMinusWithDouble() {
        assertEquals(1.75, 3.75 - "2".toFixedDecimal())
        assertEquals(7.75, 3.75 - "-4".toFixedDecimal())
        assertEquals(5.3, 5.55 - "0.25".toFixedDecimal())
    }
}
