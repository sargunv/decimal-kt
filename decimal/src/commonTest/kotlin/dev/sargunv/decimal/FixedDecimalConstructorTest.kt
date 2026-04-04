package dev.sargunv.decimal

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FixedDecimalConstructorTest {

    @Test
    fun integers() {
        assertEquals(0, FixedDecimal.of(0).rawValue)
        assertEquals(420000, FixedDecimal.of(42).rawValue)
        assertEquals(-170000, FixedDecimal.of(-17).rawValue)
    }

    @Test
    fun decimals() {
        assertEquals(1234567, FixedDecimal.of(123, 4567).rawValue)
        assertEquals(-1234567, FixedDecimal.of(-123, -4567).rawValue)
        assertEquals(1009999, FixedDecimal.of(100, 9999).rawValue)
        assertEquals(-1009999, FixedDecimal.of(-100, -9999).rawValue)
    }

    @Test
    fun integerOutOfRange() {
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(Long.MAX_VALUE) }
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(Long.MIN_VALUE) }
        assertFailsWith<IllegalArgumentException> {
            FixedDecimal.of(Long.MAX_VALUE / FixedDecimal.SCALE + 1)
        }
        assertFailsWith<IllegalArgumentException> {
            FixedDecimal.of(Long.MIN_VALUE / FixedDecimal.SCALE - 1)
        }
    }

    @Test
    fun fractionOutOfRange() {
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(100, 10000) }
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(100, 9999999) }
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(-100, -10000) }
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(-100, -9999999) }
    }

    @Test
    fun conflictingSign() {
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(100, -1000) }
        assertFailsWith<IllegalArgumentException> { FixedDecimal.of(-100, 1000) }
    }

    @Test
    fun maxValue() {
        assertEquals(
            Long.MAX_VALUE,
            FixedDecimal.of(Long.MAX_VALUE / FixedDecimal.SCALE, (Long.MAX_VALUE % 10000).toInt())
                .rawValue,
        )
    }

    @Test
    fun minValue() {
        assertEquals(
            Long.MIN_VALUE,
            FixedDecimal.of(Long.MIN_VALUE / FixedDecimal.SCALE, (Long.MIN_VALUE % 10000).toInt())
                .rawValue,
        )
    }
}
