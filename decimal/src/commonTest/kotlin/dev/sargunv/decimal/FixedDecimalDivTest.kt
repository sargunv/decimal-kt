package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalDivTest {

    @Test
    fun divWithByte() {
        assertEquals("0.6666".toFixedDecimal(), "2".toFixedDecimal() / 3.toByte())
        assertEquals("-1.3333".toFixedDecimal(), "-4".toFixedDecimal() / 3.toByte())
        assertEquals("0.05".toFixedDecimal(), "0.25".toFixedDecimal() / 5.toByte())
    }

    @Test
    fun divWithShort() {
        assertEquals("2".toFixedDecimal(), "10".toFixedDecimal() / 5.toShort())
        assertEquals("-2".toFixedDecimal(), "-10".toFixedDecimal() / 5.toShort())
        assertEquals("1.4691".toFixedDecimal(), "7.3456".toFixedDecimal() / 5.toShort())
    }

    @Test
    fun divWithInt() {
        assertEquals("0.4285".toFixedDecimal(), "3".toFixedDecimal() / 7)
        assertEquals("-1.2857".toFixedDecimal(), "-9".toFixedDecimal() / 7)
        assertEquals("0.0714".toFixedDecimal(), "0.5".toFixedDecimal() / 7)
    }

    @Test
    fun divWithLong() {
        assertEquals("1".toFixedDecimal(), "500".toFixedDecimal() / 500L)
        assertEquals("-1".toFixedDecimal(), "-500".toFixedDecimal() / 500L)
        assertEquals("1.0005".toFixedDecimal(), "500.25".toFixedDecimal() / 500L)
    }

    @Test
    fun divWithFixedDecimal() {
        assertEquals("0.6666".toFixedDecimal(), "2".toFixedDecimal() / "3".toFixedDecimal())
        assertEquals("-1.3333".toFixedDecimal(), "-4".toFixedDecimal() / "3".toFixedDecimal())
        assertEquals("0.5".toFixedDecimal(), "0.25".toFixedDecimal() / "0.5".toFixedDecimal())
        assertEquals(
            "1.0706".toFixedDecimal(),
            "5.2345".toFixedDecimal() / "4.8889".toFixedDecimal(),
        )
    }

    @Test
    fun divWithFractionalResults() {
        assertEquals("1".toFixedDecimal(), "0.5".toFixedDecimal() / "0.5".toFixedDecimal())
        assertEquals("3.02".toFixedDecimal(), "1.51".toFixedDecimal() / "0.5".toFixedDecimal())
        assertEquals("3.0002".toFixedDecimal(), "1.5001".toFixedDecimal() / "0.5".toFixedDecimal())
        assertEquals(
            "4999.5".toFixedDecimal(),
            "0.9999".toFixedDecimal() / "0.0002".toFixedDecimal(),
        )
    }

    @Test
    fun divWithNegativeNumbers() {
        assertEquals("-1.25".toFixedDecimal(), "-5".toFixedDecimal() / "4".toFixedDecimal())
        assertEquals("-2".toFixedDecimal(), "-5".toFixedDecimal() / "2.5".toFixedDecimal())
        assertEquals("-1".toFixedDecimal(), "-3.5".toFixedDecimal() / "3.5".toFixedDecimal())
    }

    @Test
    fun divWithZero() {
        assertEquals("0".toFixedDecimal(), "0".toFixedDecimal() / "5".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), "0".toFixedDecimal() / "0.1234".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), "0".toFixedDecimal() / "-3.4567".toFixedDecimal())
    }

    @Test
    fun inverseDivWithByte() {
        assertEquals("1.5".toFixedDecimal(), 3.toByte() / "2".toFixedDecimal())
        assertEquals("-0.75".toFixedDecimal(), 3.toByte() / "-4".toFixedDecimal())
        assertEquals("20".toFixedDecimal(), 5.toByte() / "0.25".toFixedDecimal())
    }

    @Test
    fun inverseDivWithShort() {
        assertEquals("0.5".toFixedDecimal(), 5.toShort() / "10".toFixedDecimal())
        assertEquals("-0.5".toFixedDecimal(), 5.toShort() / "-10".toFixedDecimal())
        assertEquals("0.6806".toFixedDecimal(), 5.toShort() / "7.3456".toFixedDecimal())
    }

    @Test
    fun inverseDivWithInt() {
        assertEquals("2.3333".toFixedDecimal(), 7 / "3".toFixedDecimal())
        assertEquals("-0.7777".toFixedDecimal(), 7 / "-9".toFixedDecimal())
        assertEquals("14".toFixedDecimal(), 7 / "0.5".toFixedDecimal())
    }

    @Test
    fun inverseDivWithLong() {
        assertEquals("1".toFixedDecimal(), 500L / "500".toFixedDecimal())
        assertEquals("-1".toFixedDecimal(), 500L / "-500".toFixedDecimal())
        assertEquals("0.9995".toFixedDecimal(), 500L / "500.25".toFixedDecimal())
    }

    @Test
    fun divWithFloat() {
        assertEquals(0.5714, "2".toFixedDecimal() / 3.5f, 0.0001)
        assertEquals(-1.1429, "-4".toFixedDecimal() / 3.5f, 0.0001)
        assertEquals(0.0455, "0.25".toFixedDecimal() / 5.5f, 0.0001)
    }

    @Test
    fun divWithDouble() {
        assertEquals(0.5333, "2".toFixedDecimal() / 3.75, 0.0001)
        assertEquals(-1.0667, "-4".toFixedDecimal() / 3.75, 0.0001)
        assertEquals(0.0450, "0.25".toFixedDecimal() / 5.55, 0.0001)
    }

    @Test
    fun inverseDivWithFloat() {
        assertEquals(1.75, 3.5f / "2".toFixedDecimal(), 0.0001)
        assertEquals(-0.875, 3.5f / "-4".toFixedDecimal(), 0.0001)
        assertEquals(22.0, 5.5f / "0.25".toFixedDecimal(), 0.0001)
    }

    @Test
    fun inverseDivWithDouble() {
        assertEquals(1.875, 3.75 / "2".toFixedDecimal(), 0.0001)
        assertEquals(-0.9375, 3.75 / "-4".toFixedDecimal(), 0.0001)
        assertEquals(22.2, 5.55 / "0.25".toFixedDecimal(), 0.0001)
    }
}
