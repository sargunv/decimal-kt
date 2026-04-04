package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalRangeTest {

    @Test
    fun rangeToWithByte() {
        assertEquals(3..5, "2.3".toFixedDecimal()..5.toByte())
        assertEquals(-3..-1, "-3.7".toFixedDecimal()..(-1).toByte())
    }

    @Test
    fun rangeToWithShort() {
        assertEquals(11..15, "10.6".toFixedDecimal()..15.toShort())
        assertEquals(101..105, "100.2".toFixedDecimal()..105.toShort())
    }

    @Test
    fun rangeToWithInt() {
        assertEquals(6..10, "5.75".toFixedDecimal()..10)
        assertEquals(7..12, "7.0".toFixedDecimal()..12)
        assertEquals(-8..-5, "-8.25".toFixedDecimal()..-5)
    }

    @Test
    fun rangeToWithLong() {
        assertEquals(1001L..1005L, "1000.5".toFixedDecimal()..1005L)
        assertEquals(2000L..2005L, "2000.0".toFixedDecimal()..2005L)
    }

    @Test
    fun rangeUntilWithByte() {
        assertEquals(3..<5, "2.3".toFixedDecimal()..<5.toByte())
        assertEquals(-3..<-1, "-3.7".toFixedDecimal()..<(-1).toByte())
    }

    @Test
    fun rangeUntilWithShort() {
        assertEquals(11..<15, "10.6".toFixedDecimal()..<15.toShort())
        assertEquals(12..<18, "12.0".toFixedDecimal()..<18.toShort())
    }

    @Test
    fun rangeUntilWithInt() {
        assertEquals(6..<10, "5.75".toFixedDecimal()..<10)
        assertEquals(8..<12, "7.25".toFixedDecimal()..<12)
        assertEquals(-8..<-5, "-8.25".toFixedDecimal()..<(-5))
    }

    @Test
    fun rangeUntilWithLong() {
        assertEquals(1001L..<1005L, "1000.5".toFixedDecimal()..<1005L)
        assertEquals(2000L..<2005L, "2000.0".toFixedDecimal()..<2005L)
    }

    @Test
    fun rangeBehaviorWithFractionalParts() {
        assertEquals(6..10, "5.1".toFixedDecimal()..10)
        assertEquals(6..10, "5.4999".toFixedDecimal()..10)
        assertEquals(6..10, "5.5".toFixedDecimal()..10)
        assertEquals(6..10, "5.9999".toFixedDecimal()..10)
    }

    @Test
    fun rangeUntilBehaviorWithFractionalParts() {
        assertEquals(6..<10, "5.1".toFixedDecimal()..<10)
        assertEquals(6..<10, "5.4999".toFixedDecimal()..<10)
        assertEquals(6..<10, "5.5".toFixedDecimal()..<10)
        assertEquals(6..<10, "5.9999".toFixedDecimal()..<10)
    }

    @Test
    fun inverseRangeToWithByte() {
        assertEquals(2..5, 2.toByte().."5.7".toFixedDecimal())
        assertEquals(-1..-3, (-1).toByte().."-3.2".toFixedDecimal())
    }

    @Test
    fun inverseRangeToWithShort() {
        assertEquals(10..15, 10.toShort().."15.6".toFixedDecimal())
        assertEquals(100..105, 100.toShort().."105.2".toFixedDecimal())
    }

    @Test
    fun inverseRangeToWithInt() {
        assertEquals(5..10, 5.."10.75".toFixedDecimal())
        assertEquals(7..12, 7.."12.0".toFixedDecimal())
        assertEquals(-5..-8, -5.."-8.25".toFixedDecimal())
    }

    @Test
    fun inverseRangeToWithLong() {
        assertEquals(1000L..1005L, 1000L.."1005.5".toFixedDecimal())
        assertEquals(2000L..2005L, 2000L.."2005.0".toFixedDecimal())
    }

    @Test
    fun inverseRangeUntilWithByte() {
        assertEquals(2..<6, 2.toByte()..<"5.7".toFixedDecimal())
        assertEquals(-1..<-4, (-1).toByte()..<"-3.2".toFixedDecimal())
    }

    @Test
    fun inverseRangeUntilWithShort() {
        assertEquals(10..<16, 10.toShort()..<"15.6".toFixedDecimal())
        assertEquals(12..<18, 12.toShort()..<"18.0".toFixedDecimal())
    }

    @Test
    fun inverseRangeUntilWithInt() {
        assertEquals(5..<11, 5..<"10.75".toFixedDecimal())
        assertEquals(7..<13, 7..<"12.25".toFixedDecimal())
        assertEquals(-5..<-9, -5..<"-8.25".toFixedDecimal())
    }

    @Test
    fun inverseRangeUntilWithLong() {
        assertEquals(1000L..<1006L, 1000L..<"1005.5".toFixedDecimal())
        assertEquals(2000L..<2005L, 2000L..<"2005.0".toFixedDecimal())
    }

    @Test
    fun inverseRangeBehaviorWithFractionalParts() {
        // Test rounding behavior with different fractional parts for inverse rangeTo
        assertEquals(5..10, 5.."10.1".toFixedDecimal())
        assertEquals(5..10, 5.."10.4999".toFixedDecimal())
        assertEquals(5..10, 5.."10.5".toFixedDecimal())
        assertEquals(5..10, 5.."10.9999".toFixedDecimal())
    }

    @Test
    fun inverseRangeUntilBehaviorWithFractionalParts() {
        // Test rounding behavior with different fractional parts for inverse rangeUntil
        assertEquals(5..<11, 5..<"10.1".toFixedDecimal())
        assertEquals(5..<11, 5..<"10.4999".toFixedDecimal())
        assertEquals(5..<11, 5..<"10.5".toFixedDecimal())
        assertEquals(5..<11, 5..<"10.9999".toFixedDecimal())
    }
}
