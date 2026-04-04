package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalConversionTest {

    @Test
    fun byteToFixedDecimal() {
        assertEquals(0, 0.toByte().toFixedDecimal().rawValue)
        assertEquals(420000, 42.toByte().toFixedDecimal().rawValue)
        assertEquals(-170000, (-17).toByte().toFixedDecimal().rawValue)
        assertEquals(
            Byte.MAX_VALUE.toLong() * FixedDecimal.SCALE,
            Byte.MAX_VALUE.toFixedDecimal().rawValue,
        )
        assertEquals(
            Byte.MIN_VALUE.toLong() * FixedDecimal.SCALE,
            Byte.MIN_VALUE.toFixedDecimal().rawValue,
        )
    }

    @Test
    fun shortToFixedDecimal() {
        assertEquals(0, 0.toShort().toFixedDecimal().rawValue)
        assertEquals(420000, 42.toShort().toFixedDecimal().rawValue)
        assertEquals(-170000, (-17).toShort().toFixedDecimal().rawValue)
        assertEquals(
            Short.MAX_VALUE.toLong() * FixedDecimal.SCALE,
            Short.MAX_VALUE.toFixedDecimal().rawValue,
        )
        assertEquals(
            Short.MIN_VALUE.toLong() * FixedDecimal.SCALE,
            Short.MIN_VALUE.toFixedDecimal().rawValue,
        )
    }

    @Test
    fun intToFixedDecimal() {
        assertEquals(0, 0.toFixedDecimal().rawValue)
        assertEquals(420000, 42.toFixedDecimal().rawValue)
        assertEquals(-170000, (-17).toFixedDecimal().rawValue)
        assertEquals(
            Int.MAX_VALUE.toLong() * FixedDecimal.SCALE,
            Int.MAX_VALUE.toFixedDecimal().rawValue,
        )
        assertEquals(
            Int.MIN_VALUE.toLong() * FixedDecimal.SCALE,
            Int.MIN_VALUE.toFixedDecimal().rawValue,
        )
    }

    @Test
    fun longToFixedDecimal() {
        assertEquals(0, 0L.toFixedDecimal().rawValue)
        assertEquals(420000, 42L.toFixedDecimal().rawValue)
        assertEquals(-170000, (-17L).toFixedDecimal().rawValue)
    }

    @Test
    fun floatToFixedDecimal() {
        assertEquals(0, 0.0f.toFixedDecimal().rawValue)
        assertEquals(420000, 42.0f.toFixedDecimal().rawValue)
        assertEquals(-170000, (-17.0f).toFixedDecimal().rawValue)

        // Test decimal parts
        assertEquals(1234567, 123.4567f.toFixedDecimal().rawValue)
        assertEquals(-1234567, (-123.4567f).toFixedDecimal().rawValue)

        // Test rounding behavior
        assertEquals(1234568, 123.45679f.toFixedDecimal().rawValue)
        assertEquals(1234567, 123.45671f.toFixedDecimal().rawValue)
        assertEquals(-1234568, -123.45679f.toFixedDecimal().rawValue)
        assertEquals(-1234567, -123.45671f.toFixedDecimal().rawValue)
    }

    @Test
    fun doubleToFixedDecimal() {
        assertEquals(0, 0.0.toFixedDecimal().rawValue)
        assertEquals(420000, 42.0.toFixedDecimal().rawValue)
        assertEquals(-170000, (-17.0).toFixedDecimal().rawValue)

        // Test decimal parts
        assertEquals(1234567, 123.4567.toFixedDecimal().rawValue)
        assertEquals(-1234567, (-123.4567).toFixedDecimal().rawValue)

        // Test rounding behavior
        assertEquals(1234568, 123.45679.toFixedDecimal().rawValue)
        assertEquals(1234567, 123.45671.toFixedDecimal().rawValue)
        assertEquals(-1234568, -123.45679.toFixedDecimal().rawValue)
        assertEquals(-1234567, -123.45671.toFixedDecimal().rawValue)
    }

    @Test
    fun stringToFixedDecimal() {
        assertEquals(0, "0".toFixedDecimal().rawValue)
        assertEquals(420000, "42".toFixedDecimal().rawValue)
        assertEquals(-170000, "-17".toFixedDecimal().rawValue)
        assertEquals(1234567, "123.4567".toFixedDecimal().rawValue)
        assertEquals(-1234567, "-123.4567".toFixedDecimal().rawValue)
    }

    @Test
    fun fixedDecimalToByte() {
        assertEquals(0.toByte(), FixedDecimal(0).toByte())
        assertEquals(42.toByte(), FixedDecimal(420000).toByte())
        assertEquals((-17).toByte(), FixedDecimal(-170000).toByte())

        // Test with decimal parts (should truncate towards zero)
        assertEquals(42.toByte(), FixedDecimal(420001).toByte())
        assertEquals(42.toByte(), FixedDecimal(429999).toByte())
        assertEquals((-16).toByte(), FixedDecimal(-169999).toByte())
        assertEquals((-17).toByte(), FixedDecimal(-170001).toByte())
    }

    @Test
    fun fixedDecimalToShort() {
        assertEquals(0.toShort(), FixedDecimal(0).toShort())
        assertEquals(42.toShort(), FixedDecimal(420000).toShort())
        assertEquals((-17).toShort(), FixedDecimal(-170000).toShort())

        // Test with decimal parts (should truncate towards zero)
        assertEquals(42.toShort(), FixedDecimal(420001).toShort())
        assertEquals(42.toShort(), FixedDecimal(429999).toShort())
        assertEquals((-16).toShort(), FixedDecimal(-169999).toShort())
        assertEquals((-17).toShort(), FixedDecimal(-170001).toShort())
    }

    @Test
    fun fixedDecimalToInt() {
        assertEquals(0, FixedDecimal(0).toInt())
        assertEquals(42, FixedDecimal(420000).toInt())
        assertEquals(-17, FixedDecimal(-170000).toInt())

        // Test with decimal parts (should truncate towards zero)
        assertEquals(42, FixedDecimal(420001).toInt())
        assertEquals(42, FixedDecimal(429999).toInt())
        assertEquals(-16, FixedDecimal(-169999).toInt())
        assertEquals(-17, FixedDecimal(-170001).toInt())
    }

    @Test
    fun fixedDecimalToLong() {
        assertEquals(0L, FixedDecimal(0).toLong())
        assertEquals(42L, FixedDecimal(420000).toLong())
        assertEquals(-17L, FixedDecimal(-170000).toLong())

        // Test with decimal parts (should truncate towards zero)
        assertEquals(42L, FixedDecimal(420001).toLong())
        assertEquals(42L, FixedDecimal(429999).toLong())
        assertEquals(-16L, FixedDecimal(-169999).toLong())
        assertEquals(-17L, FixedDecimal(-170001).toLong())
    }

    @Test
    fun fixedDecimalToFloat() {
        assertEquals(0.0f, FixedDecimal(0).toFloat())
        assertEquals(42.0f, FixedDecimal(420000).toFloat())
        assertEquals(-17.0f, FixedDecimal(-170000).toFloat())

        // Test with decimal parts
        assertEquals(123.4567f, FixedDecimal(1234567).toFloat())
        assertEquals(-123.4567f, FixedDecimal(-1234567).toFloat())
    }

    @Test
    fun fixedDecimalToDouble() {
        assertEquals(0.0, FixedDecimal(0).toDouble())
        assertEquals(42.0, FixedDecimal(420000).toDouble())
        assertEquals(-17.0, FixedDecimal(-170000).toDouble())

        // Test with decimal parts
        assertEquals(123.4567, FixedDecimal(1234567).toDouble())
        assertEquals(-123.4567, FixedDecimal(-1234567).toDouble())
    }
}
