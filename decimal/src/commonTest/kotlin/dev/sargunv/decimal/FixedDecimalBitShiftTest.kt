package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalBitShiftTest {

    @Test
    fun shl() {
        assertEquals("20.0000".toFixedDecimal(), "5".toFixedDecimal() shl 2)
        assertEquals("-20.0000".toFixedDecimal(), "-5".toFixedDecimal() shl 2)
    }

    @Test
    fun shr() {
        assertEquals("1.2500".toFixedDecimal(), "5".toFixedDecimal() shr 2)
        assertEquals("-1.2500".toFixedDecimal(), "-5".toFixedDecimal() shr 2)
    }

    @Test
    fun ushr() {
        assertEquals("1.2500".toFixedDecimal(), "5".toFixedDecimal() ushr 2)
        assertEquals("461168601842737.5404".toFixedDecimal(), "-5".toFixedDecimal() ushr 2)
    }
}
