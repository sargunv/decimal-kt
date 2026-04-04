package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalRoundingTest {

    @Test
    fun round() {
        // Test positive numbers
        assertEquals("5.0000", "5.0001".toFixedDecimal().round().toString())
        assertEquals("5.0000", "5.4999".toFixedDecimal().round().toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().round().toString())
        assertEquals("6.0000", "5.5001".toFixedDecimal().round().toString())
        assertEquals("6.0000", "5.9999".toFixedDecimal().round().toString())

        // Test negative numbers
        assertEquals("-5.0000", "-5.0001".toFixedDecimal().round().toString())
        assertEquals("-5.0000", "-5.4999".toFixedDecimal().round().toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().round().toString())
        assertEquals("-6.0000", "-5.5001".toFixedDecimal().round().toString())
        assertEquals("-6.0000", "-5.9999".toFixedDecimal().round().toString())

        // Test tiebreaking to even
        assertEquals("4.0000", "4.5000".toFixedDecimal().round().toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().round().toString())
        assertEquals("-4.0000", "-4.5000".toFixedDecimal().round().toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().round().toString())

        // Test exact integers
        assertEquals("5.0000", "5.0000".toFixedDecimal().round().toString())
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().round().toString())
        assertEquals("0.0000", "0.0000".toFixedDecimal().round().toString())
    }

    @Test
    fun roundUp() {
        // Test positive numbers
        assertEquals("5.0000", "5.0000".toFixedDecimal().roundUp().toString())
        assertEquals("6.0000", "5.0001".toFixedDecimal().roundUp().toString())
        assertEquals("6.0000", "5.4999".toFixedDecimal().roundUp().toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().roundUp().toString())
        assertEquals("6.0000", "5.9999".toFixedDecimal().roundUp().toString())

        // Test negative numbers
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundUp().toString())
        assertEquals("-5.0000", "-5.0001".toFixedDecimal().roundUp().toString())
        assertEquals("-5.0000", "-5.4999".toFixedDecimal().roundUp().toString())
        assertEquals("-5.0000", "-5.5000".toFixedDecimal().roundUp().toString())
        assertEquals("-5.0000", "-5.9999".toFixedDecimal().roundUp().toString())

        // Test zero
        assertEquals("0.0000", "0.0000".toFixedDecimal().roundUp().toString())
        assertEquals("1.0000", "0.0001".toFixedDecimal().roundUp().toString())
        assertEquals("0.0000", "-0.0001".toFixedDecimal().roundUp().toString())
    }

    @Test
    fun roundDown() {
        // Test positive numbers
        assertEquals("5.0000", "5.0000".toFixedDecimal().roundDown().toString())
        assertEquals("5.0000", "5.0001".toFixedDecimal().roundDown().toString())
        assertEquals("5.0000", "5.4999".toFixedDecimal().roundDown().toString())
        assertEquals("5.0000", "5.5000".toFixedDecimal().roundDown().toString())
        assertEquals("5.0000", "5.9999".toFixedDecimal().roundDown().toString())

        // Test negative numbers
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundDown().toString())
        assertEquals("-6.0000", "-5.0001".toFixedDecimal().roundDown().toString())
        assertEquals("-6.0000", "-5.4999".toFixedDecimal().roundDown().toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().roundDown().toString())
        assertEquals("-6.0000", "-5.9999".toFixedDecimal().roundDown().toString())

        // Test zero
        assertEquals("0.0000", "0.0000".toFixedDecimal().roundDown().toString())
        assertEquals("0.0000", "0.0001".toFixedDecimal().roundDown().toString())
        assertEquals("-1.0000", "-0.0001".toFixedDecimal().roundDown().toString())
    }

    @Test
    fun roundAwayFromZero() {
        // Test positive numbers
        assertEquals("5.0000", "5.0000".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("6.0000", "5.0001".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("6.0000", "5.4999".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("6.0000", "5.9999".toFixedDecimal().roundAwayFromZero().toString())

        // Test negative numbers
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("-6.0000", "-5.0001".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("-6.0000", "-5.4999".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("-6.0000", "-5.9999".toFixedDecimal().roundAwayFromZero().toString())

        // Test zero
        assertEquals("0.0000", "0.0000".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("1.0000", "0.0001".toFixedDecimal().roundAwayFromZero().toString())
        assertEquals("-1.0000", "-0.0001".toFixedDecimal().roundAwayFromZero().toString())
    }

    @Test
    fun roundTowardsZero() {
        // Test positive numbers
        assertEquals("5.0000", "5.0000".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("5.0000", "5.0001".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("5.0000", "5.4999".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("5.0000", "5.5000".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("5.0000", "5.9999".toFixedDecimal().roundTowardsZero().toString())

        // Test negative numbers
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("-5.0000", "-5.0001".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("-5.0000", "-5.4999".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("-5.0000", "-5.5000".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("-5.0000", "-5.9999".toFixedDecimal().roundTowardsZero().toString())

        // Test zero
        assertEquals("0.0000", "0.0000".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("0.0000", "0.0001".toFixedDecimal().roundTowardsZero().toString())
        assertEquals("0.0000", "-0.0001".toFixedDecimal().roundTowardsZero().toString())
    }

    @Test
    fun roundTowards() {
        // Test rounding towards a larger value (should round up)
        assertEquals("6.0000", "5.0001".toFixedDecimal().roundTowards(6L).toString())
        assertEquals("6.0000", "5.4999".toFixedDecimal().roundTowards(6L).toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().roundTowards(6L).toString())
        assertEquals("6.0000", "5.9999".toFixedDecimal().roundTowards(6L).toString())

        // Test rounding towards a smaller value (should round down)
        assertEquals("5.0000", "5.0001".toFixedDecimal().roundTowards(4L).toString())
        assertEquals("5.0000", "5.4999".toFixedDecimal().roundTowards(4L).toString())
        assertEquals("5.0000", "5.5000".toFixedDecimal().roundTowards(4L).toString())
        assertEquals("5.0000", "5.9999".toFixedDecimal().roundTowards(4L).toString())

        // Test negative numbers rounding towards a larger (less negative) value
        assertEquals("-5.0000", "-5.0001".toFixedDecimal().roundTowards(-4L).toString())
        assertEquals("-5.0000", "-5.4999".toFixedDecimal().roundTowards(-4L).toString())
        assertEquals("-5.0000", "-5.5000".toFixedDecimal().roundTowards(-4L).toString())
        assertEquals("-5.0000", "-5.9999".toFixedDecimal().roundTowards(-4L).toString())

        // Test negative numbers rounding towards a smaller (more negative) value
        assertEquals("-6.0000", "-5.0001".toFixedDecimal().roundTowards(-6L).toString())
        assertEquals("-6.0000", "-5.4999".toFixedDecimal().roundTowards(-6L).toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().roundTowards(-6L).toString())
        assertEquals("-6.0000", "-5.9999".toFixedDecimal().roundTowards(-6L).toString())

        // Test when already at the target value
        assertEquals("5.0000", "5.0000".toFixedDecimal().roundTowards(5L).toString())
        assertEquals("5.0000", "5.0001".toFixedDecimal().roundTowards(5L).toString())
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundTowards(-5L).toString())
        assertEquals("-5.0000", "-5.0001".toFixedDecimal().roundTowards(-5L).toString())

        // Test zero
        assertEquals("0.0000", "0.0000".toFixedDecimal().roundTowards(0L).toString())
        assertEquals("0.0000", "0.0001".toFixedDecimal().roundTowards(0L).toString())
        assertEquals("0.0000", "-0.0001".toFixedDecimal().roundTowards(0L).toString())
    }

    @Test
    fun roundAwayFrom() {
        assertEquals("5.0000", "5.0001".toFixedDecimal().roundAwayFrom(6L).toString())
        assertEquals("5.0000", "5.4999".toFixedDecimal().roundAwayFrom(6L).toString())
        assertEquals("5.0000", "5.5000".toFixedDecimal().roundAwayFrom(6L).toString())
        assertEquals("5.0000", "5.9999".toFixedDecimal().roundAwayFrom(6L).toString())

        assertEquals("6.0000", "5.0001".toFixedDecimal().roundAwayFrom(4L).toString())
        assertEquals("6.0000", "5.4999".toFixedDecimal().roundAwayFrom(4L).toString())
        assertEquals("6.0000", "5.5000".toFixedDecimal().roundAwayFrom(4L).toString())
        assertEquals("6.0000", "5.9999".toFixedDecimal().roundAwayFrom(4L).toString())

        assertEquals("-6.0000", "-5.0001".toFixedDecimal().roundAwayFrom(-4L).toString())
        assertEquals("-6.0000", "-5.4999".toFixedDecimal().roundAwayFrom(-4L).toString())
        assertEquals("-6.0000", "-5.5000".toFixedDecimal().roundAwayFrom(-4L).toString())
        assertEquals("-6.0000", "-5.9999".toFixedDecimal().roundAwayFrom(-4L).toString())

        assertEquals("-5.0000", "-5.0001".toFixedDecimal().roundAwayFrom(-6L).toString())
        assertEquals("-5.0000", "-5.4999".toFixedDecimal().roundAwayFrom(-6L).toString())
        assertEquals("-5.0000", "-5.5000".toFixedDecimal().roundAwayFrom(-6L).toString())
        assertEquals("-5.0000", "-5.9999".toFixedDecimal().roundAwayFrom(-6L).toString())

        assertEquals("5.0000", "5.0000".toFixedDecimal().roundAwayFrom(5L).toString())
        assertEquals("6.0000", "5.0001".toFixedDecimal().roundAwayFrom(5L).toString())
        assertEquals("-5.0000", "-5.0000".toFixedDecimal().roundAwayFrom(-5L).toString())
        assertEquals("-6.0000", "-5.0001".toFixedDecimal().roundAwayFrom(-5L).toString())

        assertEquals("0.0000", "0.0000".toFixedDecimal().roundAwayFrom(0L).toString())
        assertEquals("1.0000", "0.0001".toFixedDecimal().roundAwayFrom(0L).toString())
        assertEquals("-1.0000", "-0.0001".toFixedDecimal().roundAwayFrom(0L).toString())
    }
}
