package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class FixedDecimalCompareToTest {

    @Test
    fun compareToWithFixedDecimal() {
        // Initialize a range of values for testing
        val values =
            listOf(
                FixedDecimal.of(-10, 0),
                FixedDecimal.of(-5, -7500),
                FixedDecimal.of(-5, -5000),
                FixedDecimal.of(-1, -9900),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(0, 1000),
                FixedDecimal.of(4, 9900),
                FixedDecimal.of(5, 0),
                FixedDecimal.of(5, 5000),
                FixedDecimal.of(5, 7500),
                FixedDecimal.of(6, 0),
                FixedDecimal.of(10, 0),
            )

        // Test that values are in ascending order
        for (i in 0 until values.size - 1) {
            assertTrue(
                values[i] < values[i + 1],
                "Value ${values[i]} should be less than ${values[i + 1]}",
            )
        }

        // Test equality
        val equal1 = FixedDecimal.of(5, 50)
        val equal2 = FixedDecimal.of(5, 50)
        assertEquals(equal1, equal2, "Equal FixedDecimal values should compare equal")
    }

    @Test
    fun compareToWithByte() {
        val values =
            listOf(
                FixedDecimal.of(-10, 0),
                FixedDecimal.of(-5, -50),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(5, 75),
                FixedDecimal.of(10, 0),
            )

        val bytes = listOf((-10).toByte(), (-5).toByte(), 0.toByte(), 5.toByte(), 10.toByte())

        // Test comparisons with bytes
        assertTrue(values[0] < bytes[1])
        assertTrue(values[1] < bytes[3])
        assertTrue(values[2] <= bytes[2] && values[2] >= bytes[2])
        assertTrue(values[3] > bytes[2])
        assertTrue(values[4] <= bytes[4] && values[4] >= bytes[4])
    }

    @Test
    fun compareToWithShort() {
        val values =
            listOf(
                FixedDecimal.of(-100, 0),
                FixedDecimal.of(-50, -50),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(100, 50),
                FixedDecimal.of(200, 0),
            )

        val shorts =
            listOf((-100).toShort(), (-50).toShort(), 0.toShort(), 100.toShort(), 200.toShort())

        // Test comparisons with shorts
        assertTrue(values[0] <= shorts[0] && values[0] >= shorts[0])
        assertTrue(values[1] < shorts[3])
        assertTrue(values[2] <= shorts[2] && values[2] >= shorts[2])
        assertTrue(values[3] > shorts[3])
        assertTrue(values[4] <= shorts[4] && values[4] >= shorts[4])
    }

    @Test
    fun compareToWithInt() {
        val values =
            listOf(
                FixedDecimal.of(-1000, 0),
                FixedDecimal.of(-500, -50),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(500, 75),
                FixedDecimal.of(1000, 0),
            )

        val ints = listOf(-1000, -500, 0, 500, 1000)

        // Test comparisons with ints
        assertTrue(values[0] <= ints[0] && values[0] >= ints[0])
        assertTrue(values[1] < ints[3])
        assertTrue(values[2] <= ints[2] && values[2] >= ints[2])
        assertTrue(values[3] > ints[3])
        assertTrue(values[4] <= ints[4] && values[4] >= ints[4])

        // Test edge cases
        val maxInt = FixedDecimal.of(Int.MAX_VALUE.toLong(), 0)
        val minInt = FixedDecimal.of(Int.MIN_VALUE.toLong(), 0)
        assertTrue(maxInt <= Int.MAX_VALUE && maxInt >= Int.MAX_VALUE)
        assertTrue(minInt <= Int.MIN_VALUE && minInt >= Int.MIN_VALUE)
        assertTrue(maxInt > 0)
        assertTrue(minInt < 0)
    }

    @Test
    fun compareToWithLong() {
        val values =
            listOf(
                FixedDecimal.of(-1000000L, 0),
                FixedDecimal.of(-500000L, -50),
                FixedDecimal.of(0L, 0),
                FixedDecimal.of(500000L, 75),
                FixedDecimal.of(1000000L, 0),
            )

        val longs = listOf(-1000000L, -500000L, 0L, 500000L, 1000000L)

        // Test comparisons with longs
        assertTrue(values[0] <= longs[0] && values[0] >= longs[0])
        assertTrue(values[1] < longs[3])
        assertTrue(values[2] <= longs[2] && values[2] >= longs[2])
        assertTrue(values[3] > longs[3])
        assertTrue(values[4] <= longs[4] && values[4] >= longs[4])
    }

    @Test
    fun compareToWithFloat() {
        val values =
            listOf(
                FixedDecimal.of(-100, 0),
                FixedDecimal.of(-50, -5000),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(50, 7500),
                FixedDecimal.of(100, 0),
            )

        val floats = listOf(-100.0f, -50.0f, 0.0f, 50.0f, 100.0f)

        // Test comparisons with floats
        assertTrue(values[0] <= floats[0] && values[0] >= floats[0])
        assertTrue(values[1] < floats[3])
        assertTrue(values[2] <= floats[2] && values[2] >= floats[2])
        assertTrue(values[3] > floats[3])
        assertTrue(values[4] <= floats[4] && values[4] >= floats[4])
    }

    @Test
    fun compareToWithDouble() {
        val values =
            listOf(
                FixedDecimal.of(-100, 0),
                FixedDecimal.of(-50, -50),
                FixedDecimal.of(0, 0),
                FixedDecimal.of(50, 75),
                FixedDecimal.of(100, 0),
            )

        val doubles = listOf(-100.0, -50.0, 0.0, 50.0, 100.0)

        // Test comparisons with doubles
        assertTrue(values[0] <= doubles[0] && values[0] >= doubles[0])
        assertTrue(values[1] < doubles[3])
        assertTrue(values[2] <= doubles[2] && values[2] >= doubles[2])
        assertTrue(values[3] > doubles[3])
        assertTrue(values[4] <= doubles[4] && values[4] >= doubles[4])

        // Test special values
        val zero = FixedDecimal.of(0, 0)
        assertTrue(zero <= 0.0 && zero >= 0.0)
        assertTrue(zero < Double.MIN_VALUE)
        assertTrue(zero > -Double.MIN_VALUE)
    }

    @Test
    fun inverseCompareToWithByte() {
        val dec = FixedDecimal.of(5, 5000)
        assertTrue(5.toByte() < dec)
        assertTrue(6.toByte() > dec)
        assertTrue(5.toByte() < dec)
    }

    @Test
    fun inverseCompareToWithShort() {
        val dec = FixedDecimal.of(100, 5000)
        assertTrue(100.toShort() < dec)
        assertTrue(101.toShort() > dec)
    }

    @Test
    fun inverseCompareToWithInt() {
        val dec = FixedDecimal.of(42, 7500)
        assertTrue(42 < dec)
        assertTrue(43 > dec)
    }

    @Test
    fun inverseCompareToWithLong() {
        val dec = FixedDecimal.of(1000L, 5000)
        assertTrue(1000L < dec)
        assertTrue(1001L > dec)
    }

    @Test
    fun inverseCompareToWithFloat() {
        val dec = FixedDecimal.of(3, 1400)
        assertTrue(3.0f < dec)
        assertTrue(4.0f > dec)
    }

    @Test
    fun inverseCompareToWithDouble() {
        val dec = FixedDecimal.of(7, 2500)
        assertTrue(7.0 < dec)
        assertTrue(8.0 > dec)
        assertTrue(7.25 <= dec && 7.25 >= dec)
    }
}
