package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalRemTest {

    @Test
    fun remainderWithWholeNumbers() {
        assertEquals(
            "0".toFixedDecimal(),
            "10".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "11".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "9".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "0".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithFractionalNumbers() {
        // 5.1234 / 5.0000 = 1.0246, remainder = 5.1234 - 1.0246 * 5.0000 = 0.0004
        assertEquals(
            "0.0004".toFixedDecimal(),
            "5.1234".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        // 5.6234 / 5.0000 = 1.1246, remainder = 5.6234 - 1.1246 * 5.0000 = 0.0004
        assertEquals(
            "0.0004".toFixedDecimal(),
            "5.6234".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        // 7.1234 / 5.0000 = 1.4246, remainder = 7.1234 - 1.4246 * 5.0000 = 0.0004
        assertEquals(
            "0.0004".toFixedDecimal(),
            "7.1234".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        // 0.0001 / 5.0000 = 0.0000, remainder = 0.0001 - 0.0000 * 5.0000 = 0.0001
        assertEquals(
            "0.0001".toFixedDecimal(),
            "0.0001".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithSmallDivisors() {
        // 1.0001 / 1.0000 = 1.0001, remainder = 1.0001 - 1.0001 * 1.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.0001".toFixedDecimal().fractionalRemainder("1".toFixedDecimal()),
        )
        // 1.5000 / 1.0000 = 1.5000, remainder = 1.5000 - 1.5000 * 1.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.5000".toFixedDecimal().fractionalRemainder("1".toFixedDecimal()),
        )
        // 1.9999 / 1.0000 = 1.9999, remainder = 1.9999 - 1.9999 * 1.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.9999".toFixedDecimal().fractionalRemainder("1".toFixedDecimal()),
        )
        // 2.0002 / 2.0000 = 1.0001, remainder = 2.0002 - 1.0001 * 2.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "2.0002".toFixedDecimal().fractionalRemainder("2".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithLargeDivisors() {
        // 1234567890.1234 / 9999999999.0000 = 0.1234
        // remainder = 1234567890.1234 - 0.1234 * 9999999999.0000 = 567890.2468
        assertEquals(
            "567890.2468".toFixedDecimal(),
            "1234567890.1234".toFixedDecimal().fractionalRemainder("9999999999".toFixedDecimal()),
        )
        // 1234567890.1234 / 2000000000.0000 = 0.6172
        // remainder = 1234567890.1234 - 0.6172 * 2000000000.0000 = 167890.1234
        assertEquals(
            "167890.1234".toFixedDecimal(),
            "1234567890.1234".toFixedDecimal().fractionalRemainder("2000000000".toFixedDecimal()),
        )
        // 1234567890.1234 / 1000000000.0000 = 1.2345
        // remainder = 1234567890.1234 - 1.2345 * 1000000000.0000 = 67890.1234
        assertEquals(
            "67890.1234".toFixedDecimal(),
            "1234567890.1234".toFixedDecimal().fractionalRemainder("1000000000".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithNegativeNumbers() {
        // -5.1234 / 5.0000 = -1.0246, remainder = -5.1234 - (-1.0246) * 5.0000 = -0.0004
        assertEquals(
            "-0.0004".toFixedDecimal(),
            "-5.1234".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        // 5.1234 / -5.0000 = -1.0246, remainder = 5.1234 - (-1.0246) * (-5.0000) = 0.0004
        assertEquals(
            "0.0004".toFixedDecimal(),
            "5.1234".toFixedDecimal().fractionalRemainder("-5".toFixedDecimal()),
        )
        // -5.1234 / -5.0000 = 1.0246, remainder = -5.1234 - 1.0246 * (-5.0000) = -0.0004
        assertEquals(
            "-0.0004".toFixedDecimal(),
            "-5.1234".toFixedDecimal().fractionalRemainder("-5".toFixedDecimal()),
        )
        // -11.0000 / 5.0000 = -2.2000, remainder = -11.0000 - (-2.2000) * 5.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "-11".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        // 11.0000 / -5.0000 = -2.2000, remainder = 11.0000 - (-2.2000) * (-5.0000) = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "11".toFixedDecimal().fractionalRemainder("-5".toFixedDecimal()),
        )
        // -11.0000 / -5.0000 = 2.2000, remainder = -11.0000 - 2.2000 * (-5.0000) = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "-11".toFixedDecimal().fractionalRemainder("-5".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithZero() {
        assertEquals(
            "0".toFixedDecimal(),
            "0".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "0".toFixedDecimal().fractionalRemainder("0.1234".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "0".toFixedDecimal().fractionalRemainder("-3.4567".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithSameNumber() {
        assertEquals(
            "0".toFixedDecimal(),
            "5".toFixedDecimal().fractionalRemainder("5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "5.1234".toFixedDecimal().fractionalRemainder("5.1234".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "-5".toFixedDecimal().fractionalRemainder("-5".toFixedDecimal()),
        )
        assertEquals(
            "0".toFixedDecimal(),
            "-5.1234".toFixedDecimal().fractionalRemainder("-5.1234".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithPrecision() {
        // 1.0001 / 0.5000 = 2.0002, remainder = 1.0001 - 2.0002 * 0.5000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.0001".toFixedDecimal().fractionalRemainder("0.5".toFixedDecimal()),
        )
        // 1.0002 / 0.5000 = 2.0004, remainder = 1.0002 - 2.0004 * 0.5000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.0002".toFixedDecimal().fractionalRemainder("0.5".toFixedDecimal()),
        )
        // 1.0003 / 0.5000 = 2.0005, remainder = 1.0003 - 2.0005 * 0.5000 = 0.0001
        assertEquals(
            "0.0001".toFixedDecimal(),
            "1.0003".toFixedDecimal().fractionalRemainder("0.5".toFixedDecimal()),
        )
        // 1.0004 / 0.5000 = 2.0008, remainder = 1.0004 - 2.0008 * 0.5000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.0004".toFixedDecimal().fractionalRemainder("0.5".toFixedDecimal()),
        )
    }

    @Test
    fun remainderWithDecimalDivisors() {
        // 5.1234 / 2.5000 = 2.0493, remainder = 5.1234 - 2.0493 * 2.5000 = 0.0002
        assertEquals(
            "0.0002".toFixedDecimal(),
            "5.1234".toFixedDecimal().fractionalRemainder("2.5".toFixedDecimal()),
        )
        // 5.6234 / 2.5000 = 2.2493, remainder = 5.6234 - 2.2493 * 2.5000 = 0.0002
        assertEquals(
            "0.0002".toFixedDecimal(),
            "5.6234".toFixedDecimal().fractionalRemainder("2.5".toFixedDecimal()),
        )
        // 7.6234 / 2.5000 = 3.0493, remainder = 7.6234 - 3.0493 * 2.5000 = 0.0002
        assertEquals(
            "0.0002".toFixedDecimal(),
            "7.6234".toFixedDecimal().fractionalRemainder("2.5".toFixedDecimal()),
        )
        // 0.2501 / 0.2500 = 1.0004, remainder = 0.2501 - 1.0004 * 0.2500 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "0.2501".toFixedDecimal().fractionalRemainder("0.25".toFixedDecimal()),
        )
    }

    @Test
    fun remainderEdgeCases() {
        // 0.9999 / 1.0000 = 0.9999, remainder = 0.9999 - 0.9999 * 1.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "0.9999".toFixedDecimal().fractionalRemainder("1".toFixedDecimal()),
        )
        // 1.9999 / 1.0000 = 1.9999, remainder = 1.9999 - 1.9999 * 1.0000 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "1.9999".toFixedDecimal().fractionalRemainder("1".toFixedDecimal()),
        )
        // 0.0001 / 0.0002 = 0.5000, remainder = 0.0001 - 0.5000 * 0.0002 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "0.0001".toFixedDecimal().fractionalRemainder("0.0002".toFixedDecimal()),
        )
        // 0.0003 / 0.0002 = 1.5000, remainder = 0.0003 - 1.5000 * 0.0002 = 0.0000
        assertEquals(
            "0".toFixedDecimal(),
            "0.0003".toFixedDecimal().fractionalRemainder("0.0002".toFixedDecimal()),
        )
    }
}
