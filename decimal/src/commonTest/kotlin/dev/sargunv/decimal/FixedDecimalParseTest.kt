package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FixedDecimalParseTest {

    @Test
    fun parseIntegers() {
        assertEquals(0, FixedDecimal.parse("0").rawValue)
        assertEquals(420000, FixedDecimal.parse("42").rawValue)
        assertEquals(-170000, FixedDecimal.parse("-17").rawValue)
        assertEquals(1230000, FixedDecimal.parse("123").rawValue)
        assertEquals(-1230000, FixedDecimal.parse("-123").rawValue)
    }

    @Test
    fun parseDecimals() {
        assertEquals(1234567, FixedDecimal.parse("123.4567").rawValue)
        assertEquals(-1234567, FixedDecimal.parse("-123.4567").rawValue)
        assertEquals(1000001, FixedDecimal.parse("100.0001").rawValue)
        assertEquals(-1000001, FixedDecimal.parse("-100.0001").rawValue)
    }

    @Test
    fun parseZeros() {
        assertEquals(0, FixedDecimal.parse("0").rawValue)
        assertEquals(0, FixedDecimal.parse("0.0").rawValue)
        assertEquals(0, FixedDecimal.parse("0.0000").rawValue)
        assertEquals(0, FixedDecimal.parse("-0").rawValue)
        assertEquals(0, FixedDecimal.parse("-0.0").rawValue)
        assertEquals(0, FixedDecimal.parse("-0.0000").rawValue)
    }

    @Test
    fun parseVariousPrecisions() {
        // 1 decimal place
        assertEquals(1231000, FixedDecimal.parse("123.1").rawValue)
        assertEquals(1234000, FixedDecimal.parse("123.4").rawValue)

        // 2 decimal places
        assertEquals(1231200, FixedDecimal.parse("123.12").rawValue)
        assertEquals(1234500, FixedDecimal.parse("123.45").rawValue)

        // 3 decimal places
        assertEquals(1231230, FixedDecimal.parse("123.123").rawValue)
        assertEquals(1234560, FixedDecimal.parse("123.456").rawValue)

        // 4 decimal places (exact)
        assertEquals(1231234, FixedDecimal.parse("123.1234").rawValue)
        assertEquals(1234567, FixedDecimal.parse("123.4567").rawValue)

        // More than 4 decimal places (should round)
        assertEquals(1234568, FixedDecimal.parse("123.45678").rawValue) // rounds up
        assertEquals(1231234, FixedDecimal.parse("123.12344").rawValue) // rounds down
        assertEquals(1231235, FixedDecimal.parse("123.12345").rawValue) // rounds up
    }

    @Test
    fun parseFractionalPadding() {
        assertEquals(1, FixedDecimal.parse("0.0001").rawValue)
        assertEquals(0, FixedDecimal.parse("0.00001").rawValue) // rounds to 0
        assertEquals(10, FixedDecimal.parse("0.0010").rawValue)
        assertEquals(1, FixedDecimal.parse("0.00010").rawValue)
        assertEquals(100, FixedDecimal.parse("0.0100").rawValue)
        assertEquals(1000, FixedDecimal.parse("0.1000").rawValue)
        assertEquals(1000, FixedDecimal.parse("0.10000").rawValue)

        assertEquals(-1, FixedDecimal.parse("-0.0001").rawValue)
        assertEquals(-10, FixedDecimal.parse("-0.0010").rawValue)
        assertEquals(-100, FixedDecimal.parse("-0.0100").rawValue)
        assertEquals(-1000, FixedDecimal.parse("-0.1000").rawValue)
    }

    @Test
    fun parseSmallValues() {
        assertEquals(0, FixedDecimal.parse("0.00001").rawValue) // rounds to 0
        assertEquals(1, FixedDecimal.parse("0.0001").rawValue)
        assertEquals(10, FixedDecimal.parse("0.001").rawValue)
        assertEquals(100, FixedDecimal.parse("0.01").rawValue)
        assertEquals(1000, FixedDecimal.parse("0.1").rawValue)

        assertEquals(0, FixedDecimal.parse("-0.00001").rawValue) // rounds to 0
        assertEquals(-1, FixedDecimal.parse("-0.0001").rawValue)
        assertEquals(-10, FixedDecimal.parse("-0.001").rawValue)
        assertEquals(-100, FixedDecimal.parse("-0.01").rawValue)
        assertEquals(-1000, FixedDecimal.parse("-0.1").rawValue)
    }

    @Test
    fun emptyParts() {
        assertEquals(1230000, FixedDecimal.parse("123.").rawValue)
        assertEquals(1230, FixedDecimal.parse(".123").rawValue)
    }

    @Test
    fun parseInvalidFormats() {
        // Multiple dots
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("123.456.789") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("1.2.3") }

        // Empty strings
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse(".") }

        // Non-numeric characters
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("abc") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12a.34") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12.3b4") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12.34c") }

        // Special characters
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12 34") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12,34") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("$12.34") }
        assertFailsWith<NumberFormatException> { FixedDecimal.parse("12.34%") }
    }

    @Test
    fun parseRounding() {
        // Values that should round up
        assertEquals(10000, FixedDecimal.parse("0.99995").rawValue)
        assertEquals(20000, FixedDecimal.parse("1.99995").rawValue)

        // Values that should round down
        assertEquals(9999, FixedDecimal.parse("0.99994").rawValue)
        assertEquals(19999, FixedDecimal.parse("1.99994").rawValue)
    }

    @Test
    fun parseWithLeadingTrailingZeros() {
        assertEquals(1230000, FixedDecimal.parse("00123.0000").rawValue)
        assertEquals(1230000, FixedDecimal.parse("123.000000").rawValue)
        assertEquals(4560000, FixedDecimal.parse("00000456.000000000000").rawValue)
        assertEquals(-7890000, FixedDecimal.parse("-000789.000").rawValue)
    }
}
