package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalTimesTest {

    @Test
    fun timesWithByte() {
        assertEquals("6".toFixedDecimal(), "2".toFixedDecimal() * 3.toByte())
        assertEquals("-12".toFixedDecimal(), "-4".toFixedDecimal() * 3.toByte())
        assertEquals("1.25".toFixedDecimal(), "0.25".toFixedDecimal() * 5.toByte())
    }

    @Test
    fun timesWithShort() {
        assertEquals("50".toFixedDecimal(), "10".toFixedDecimal() * 5.toShort())
        assertEquals("-50".toFixedDecimal(), "-10".toFixedDecimal() * 5.toShort())
        assertEquals("36.728".toFixedDecimal(), "7.3456".toFixedDecimal() * 5.toShort())
    }

    @Test
    fun timesWithInt() {
        assertEquals("21".toFixedDecimal(), "3".toFixedDecimal() * 7)
        assertEquals("-63".toFixedDecimal(), "-9".toFixedDecimal() * 7)
        assertEquals("3.5".toFixedDecimal(), "0.5".toFixedDecimal() * 7)
    }

    @Test
    fun timesWithLong() {
        assertEquals("250000".toFixedDecimal(), "500".toFixedDecimal() * 500L)
        assertEquals("-250000".toFixedDecimal(), "-500".toFixedDecimal() * 500L)
        assertEquals("250125".toFixedDecimal(), "500.25".toFixedDecimal() * 500L)
    }

    @Test
    fun timesWithFixedDecimal() {
        assertEquals("6".toFixedDecimal(), "2".toFixedDecimal() * "3".toFixedDecimal())
        assertEquals("-12".toFixedDecimal(), "-4".toFixedDecimal() * "3".toFixedDecimal())
        assertEquals("0.125".toFixedDecimal(), "0.25".toFixedDecimal() * "0.5".toFixedDecimal())
        assertEquals(
            "25.5909".toFixedDecimal(),
            "5.2345".toFixedDecimal() * "4.8889".toFixedDecimal(),
        )
    }

    @Test
    fun timesWithFractionalResults() {
        assertEquals("0.25".toFixedDecimal(), "0.5".toFixedDecimal() * "0.5".toFixedDecimal())
        assertEquals("0.75".toFixedDecimal(), "1.5001".toFixedDecimal() * "0.5".toFixedDecimal())
        assertEquals(
            "0.0002".toFixedDecimal(),
            "1.0001".toFixedDecimal() * "0.0002".toFixedDecimal(),
        )
    }

    @Test
    fun timesWithNegativeNumbers() {
        assertEquals("-20".toFixedDecimal(), "-5".toFixedDecimal() * "4".toFixedDecimal())
        assertEquals("-12.5".toFixedDecimal(), "-5".toFixedDecimal() * "2.5".toFixedDecimal())
        assertEquals("-12.25".toFixedDecimal(), "-3.5".toFixedDecimal() * "3.5".toFixedDecimal())
    }

    @Test
    fun timesWithZero() {
        assertEquals("0".toFixedDecimal(), "5".toFixedDecimal() * "0".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), "0".toFixedDecimal() * "0.1234".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), "-3.4567".toFixedDecimal() * "0".toFixedDecimal())
    }

    @Test
    fun inverseTimesWithByte() {
        assertEquals("6".toFixedDecimal(), 3.toByte() * "2".toFixedDecimal())
        assertEquals("-12".toFixedDecimal(), 3.toByte() * "-4".toFixedDecimal())
        assertEquals("1.25".toFixedDecimal(), 5.toByte() * "0.25".toFixedDecimal())
    }

    @Test
    fun inverseTimesWithShort() {
        assertEquals("50".toFixedDecimal(), 5.toShort() * "10".toFixedDecimal())
        assertEquals("-50".toFixedDecimal(), 5.toShort() * "-10".toFixedDecimal())
        assertEquals("36.728".toFixedDecimal(), 5.toShort() * "7.3456".toFixedDecimal())
    }

    @Test
    fun inverseTimesWithInt() {
        assertEquals("21".toFixedDecimal(), 7 * "3".toFixedDecimal())
        assertEquals("-63".toFixedDecimal(), 7 * "-9".toFixedDecimal())
        assertEquals("3.5".toFixedDecimal(), 7 * "0.5".toFixedDecimal())
    }

    @Test
    fun inverseTimesWithLong() {
        assertEquals("250000".toFixedDecimal(), 500L * "500".toFixedDecimal())
        assertEquals("-250000".toFixedDecimal(), 500L * "-500".toFixedDecimal())
        assertEquals("250125".toFixedDecimal(), 500L * "500.25".toFixedDecimal())
    }

    @Test
    fun timesWithFloat() {
        assertEquals(7.0, "2".toFixedDecimal() * 3.5f)
        assertEquals(-14.0, "-4".toFixedDecimal() * 3.5f)
        assertEquals(1.375, "0.25".toFixedDecimal() * 5.5f)
    }

    @Test
    fun timesWithDouble() {
        assertEquals(7.5, "2".toFixedDecimal() * 3.75)
        assertEquals(-15.0, "-4".toFixedDecimal() * 3.75)
        assertEquals(1.3875, "0.25".toFixedDecimal() * 5.55)
    }

    @Test
    fun inverseTimesWithFloat() {
        assertEquals(7.0, 3.5f * "2".toFixedDecimal())
        assertEquals(-14.0, 3.5f * "-4".toFixedDecimal())
        assertEquals(1.375, 5.5f * "0.25".toFixedDecimal())
    }

    @Test
    fun inverseTimesWithDouble() {
        assertEquals(7.5, 3.75 * "2".toFixedDecimal())
        assertEquals(-15.0, 3.75 * "-4".toFixedDecimal())
        assertEquals(1.3875, 5.55 * "0.25".toFixedDecimal())
    }
}
