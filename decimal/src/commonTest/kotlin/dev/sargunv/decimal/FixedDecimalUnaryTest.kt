package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals

class FixedDecimalUnaryTest {

    @Test
    fun unaryPlus() {
        assertEquals("5.1234".toFixedDecimal(), +"5.1234".toFixedDecimal())
        assertEquals("-3.4567".toFixedDecimal(), +"-3.4567".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), +"0".toFixedDecimal())
    }

    @Test
    fun unaryMinus() {
        assertEquals("-5.1234".toFixedDecimal(), -"5.1234".toFixedDecimal())
        assertEquals("3.4567".toFixedDecimal(), -"-3.4567".toFixedDecimal())
        assertEquals("0".toFixedDecimal(), -"0".toFixedDecimal())
    }

    @Test
    fun inc() {
        assertEquals("6.1234".toFixedDecimal(), "5.1234".toFixedDecimal().inc())
        assertEquals("-2.4567".toFixedDecimal(), "-3.4567".toFixedDecimal().inc())
        assertEquals("1".toFixedDecimal(), "0".toFixedDecimal().inc())
    }

    @Test
    fun dec() {
        assertEquals("4.1234".toFixedDecimal(), "5.1234".toFixedDecimal().dec())
        assertEquals("-4.4567".toFixedDecimal(), "-3.4567".toFixedDecimal().dec())
        assertEquals("-1".toFixedDecimal(), "0".toFixedDecimal().dec())
    }
}
