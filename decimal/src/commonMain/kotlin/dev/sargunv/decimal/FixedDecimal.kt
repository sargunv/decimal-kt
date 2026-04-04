@file:Suppress("NOTHING_TO_INLINE")
@file:JvmSynthetic

package dev.sargunv.decimal

import kotlin.jvm.JvmInline
import kotlin.jvm.JvmSynthetic
import kotlin.math.absoluteValue
import kotlin.math.roundToInt
import kotlin.math.sign

/** Represents a fixed-point decimal number as a [Long] with four decimal places precision. */
@JvmInline
public value class FixedDecimal
@PublishedApi
internal constructor(@PublishedApi internal val rawValue: Long) : Comparable<FixedDecimal> {

    /**
     * The integer part of the decimal number.
     *
     * Example:
     * ```kt
     * val d = "5.67".toFixedDecimal()
     * d.integerPart // returns 5L
     * ```
     */
    public inline val integerPart: Long
        get() = rawValue / SCALE

    /**
     * The fractional part of the decimal number multiplied by 10,000.
     *
     * Example:
     * ```kt
     * val d = "5.67".toFixedDecimal()
     * d.fractionalPart // returns 6700
     *
     * val e = "5.0067".toFixedDecimal()
     * e.fractionalPart // returns 67
     * ```
     */
    public inline val fractionalPart: Int
        get() = (rawValue % SCALE).toInt()

    /** Returns the absolute value of this value. */
    public inline val absoluteValue: FixedDecimal
        get() = FixedDecimal(rawValue.absoluteValue)

    /**
     * Returns the sign of this value:
     * - `-1` if the value is negative
     * - `0` if it's zero
     * - `1` if it's positive.
     */
    public inline val sign: Int
        get() = rawValue.sign

    /** Adds another [FixedDecimal] to this one and returns the result. */
    public inline operator fun plus(other: FixedDecimal): FixedDecimal =
        FixedDecimal(rawValue + other.rawValue)

    /** Adds a [Byte] value to this [FixedDecimal] and returns the result as a [FixedDecimal]. */
    public inline operator fun plus(other: Byte): FixedDecimal = plus(other.toLong())

    /** Adds a [Short] value to this [FixedDecimal] and returns the result as a [FixedDecimal]. */
    public inline operator fun plus(other: Short): FixedDecimal = plus(other.toLong())

    /** Adds an [Int] value to this [FixedDecimal] and returns the result as a [FixedDecimal]. */
    public inline operator fun plus(other: Int): FixedDecimal = plus(other.toLong())

    /** Adds a [Long] value to this [FixedDecimal] and returns the result as a [FixedDecimal]. */
    public inline operator fun plus(other: Long): FixedDecimal = plus(other.toFixedDecimal())

    /** Adds a [Float] value to this [FixedDecimal] and returns the result as a [Double]. */
    public inline operator fun plus(other: Float): Double = toDouble() + other

    /** Adds a [Double] value to this [FixedDecimal] and returns the result as a [Double]. */
    public inline operator fun plus(other: Double): Double = toDouble() + other

    /** Subtracts another [FixedDecimal] from this one and returns the result. */
    public inline operator fun minus(other: FixedDecimal): FixedDecimal =
        FixedDecimal(rawValue - other.rawValue)

    /**
     * Subtracts a [Byte] value from this [FixedDecimal] and returns the result as a [FixedDecimal].
     */
    public inline operator fun minus(other: Byte): FixedDecimal = minus(other.toLong())

    /**
     * Subtracts a [Short] value from this [FixedDecimal] and returns the result as a
     * [FixedDecimal].
     */
    public inline operator fun minus(other: Short): FixedDecimal = minus(other.toLong())

    /**
     * Subtracts an [Int] value from this [FixedDecimal] and returns the result as a [FixedDecimal].
     */
    public inline operator fun minus(other: Int): FixedDecimal = minus(other.toLong())

    /**
     * Subtracts a [Long] value from this [FixedDecimal] and returns the result as a [FixedDecimal].
     */
    public inline operator fun minus(other: Long): FixedDecimal = minus(other.toFixedDecimal())

    /** Subtracts a [Float] value from this [FixedDecimal] and returns the result as a [Double]. */
    public inline operator fun minus(other: Float): Double = toDouble() - other

    /** Subtracts a [Double] value from this [FixedDecimal] and returns the result as a [Double]. */
    public inline operator fun minus(other: Double): Double = toDouble() - other

    /**
     * Divides this [FixedDecimal] by another [FixedDecimal] by truncating division and returns the
     * result.
     */
    public operator fun div(other: FixedDecimal): FixedDecimal =
        ofUnchecked(
            integerPart = rawValue / other.rawValue,
            fractionalPart =
                ((rawValue % other.rawValue).toDouble() / other.rawValue * SCALE).toInt(),
        )

    /**
     * Divides this [FixedDecimal] by a [Byte] value by truncating division and returns the result
     * as a [FixedDecimal].
     */
    public inline operator fun div(other: Byte): FixedDecimal = div(other.toLong())

    /**
     * Divides this [FixedDecimal] by a [Short] value by truncating division and returns the result
     * as a [FixedDecimal].
     */
    public inline operator fun div(other: Short): FixedDecimal = div(other.toLong())

    /**
     * Divides this [FixedDecimal] by an [Int] value by truncating division and returns the result
     * as a [FixedDecimal].
     */
    public inline operator fun div(other: Int): FixedDecimal = div(other.toLong())

    /**
     * Divides this [FixedDecimal] by a [Long] value by truncating division and returns the result
     * as a [FixedDecimal].
     */
    public inline operator fun div(other: Long): FixedDecimal = FixedDecimal(rawValue / other)

    /**
     * Divides this [FixedDecimal] by a [Float] value by truncating division and returns the result
     * as a [Double].
     */
    public inline operator fun div(other: Float): Double = toDouble() / other

    /**
     * Divides this [FixedDecimal] by a [Double] value by truncating division and returns the result
     * as a [Double].
     */
    public inline operator fun div(other: Double): Double = toDouble() / other

    /**
     * Calculates the remainder when this [FixedDecimal] is divided by another [FixedDecimal] by
     * truncating division. The truncation happens after the fourth decimal place, so this is
     * different from integer division and the [rem][Long.rem] operator.
     */
    public inline fun fractionalRemainder(other: FixedDecimal): FixedDecimal =
        this - this / other * other

    /** Multiplies this [FixedDecimal] by another [FixedDecimal] and returns the result. */
    public operator fun times(other: FixedDecimal): FixedDecimal {
        val f = integerPart * other.integerPart * SCALE
        val o = integerPart * other.fractionalPart
        val i = fractionalPart * other.integerPart
        val l = fractionalPart * other.fractionalPart / SCALE
        return FixedDecimal(f + o + i + l)
    }

    /**
     * Multiplies this [FixedDecimal] by a [Byte] value and returns the result as a [FixedDecimal].
     */
    public inline operator fun times(other: Byte): FixedDecimal = times(other.toLong())

    /**
     * Multiplies this [FixedDecimal] by a [Short] value and returns the result as a [FixedDecimal].
     */
    public inline operator fun times(other: Short): FixedDecimal = times(other.toLong())

    /**
     * Multiplies this [FixedDecimal] by an [Int] value and returns the result as a [FixedDecimal].
     */
    public inline operator fun times(other: Int): FixedDecimal = times(other.toLong())

    /**
     * Multiplies this [FixedDecimal] by a [Long] value and returns the result as a [FixedDecimal].
     */
    public inline operator fun times(other: Long): FixedDecimal = FixedDecimal(rawValue * other)

    /** Multiplies this [FixedDecimal] by a [Float] value and returns the result as a [Double]. */
    public inline operator fun times(other: Float): Double = toDouble() * other

    /** Multiplies this [FixedDecimal] by a [Double] value and returns the result as a [Double]. */
    public inline operator fun times(other: Double): Double = toDouble() * other

    /** Returns this [FixedDecimal] unchanged. */
    public inline operator fun unaryPlus(): FixedDecimal = this

    /** Returns the negation of this [FixedDecimal]. */
    public inline operator fun unaryMinus(): FixedDecimal = FixedDecimal(-rawValue)

    /** Returns this [FixedDecimal] incremented by `1`. */
    public inline operator fun inc(): FixedDecimal = FixedDecimal(rawValue + SCALE)

    /** Returns this [FixedDecimal] decremented by `1`. */
    public inline operator fun dec(): FixedDecimal = FixedDecimal(rawValue - SCALE)

    /** Shifts the bits of this [FixedDecimal] left by the specified number of bits. */
    public inline infix fun shl(bitCount: Int): FixedDecimal = FixedDecimal(rawValue shl bitCount)

    /**
     * Shifts the bits of this [FixedDecimal] right by the specified number of bits, preserving the
     * sign.
     */
    public inline infix fun shr(bitCount: Int): FixedDecimal = FixedDecimal(rawValue shr bitCount)

    /**
     * Shifts the bits of this [FixedDecimal] right by the specified number of bits, filling with
     * zeros.
     */
    public inline infix fun ushr(bitCount: Int): FixedDecimal = FixedDecimal(rawValue ushr bitCount)

    /** Performs a bitwise AND between this [FixedDecimal] and another [FixedDecimal]. */
    public inline infix fun and(other: FixedDecimal): FixedDecimal =
        FixedDecimal(rawValue and other.rawValue)

    /** Performs a bitwise OR between this [FixedDecimal] and another [FixedDecimal]. */
    public inline infix fun or(other: FixedDecimal): FixedDecimal =
        FixedDecimal(rawValue or other.rawValue)

    /** Performs a bitwise XOR between this [FixedDecimal] and another [FixedDecimal]. */
    public inline infix fun xor(other: FixedDecimal): FixedDecimal =
        FixedDecimal(rawValue xor other.rawValue)

    /** Returns the bitwise inverse (complement) of this [FixedDecimal]. */
    public inline fun inv(): FixedDecimal = FixedDecimal(rawValue.inv())

    /** Returns a string representation of this [FixedDecimal] with exactly four decimal places. */
    override fun toString(): String {
        val sign = if (integerPart == 0L) fractionalPart.sign else integerPart.sign
        val signStr = if (sign < 0) "-" else ""
        return "$signStr${integerPart.absoluteValue}.${fractionalPart.absoluteValue.toString().padStart(DECIMAL_PLACES, '0')}"
    }

    /** Converts this [FixedDecimal] to a [Byte], truncating any fractional part. */
    public inline fun toByte(): Byte = toLong().toByte()

    /** Converts this [FixedDecimal] to a [Short], truncating any fractional part. */
    public inline fun toShort(): Short = toLong().toShort()

    /** Converts this [FixedDecimal] to an [Int], truncating any fractional part. */
    public inline fun toInt(): Int = toLong().toInt()

    /** Converts this [FixedDecimal] to a [Long], truncating any fractional part. */
    public inline fun toLong(): Long = integerPart

    /** Converts this [FixedDecimal] to a [Float]. */
    public inline fun toFloat(): Float = toDouble().toFloat()

    /** Converts this [FixedDecimal] to a [Double]. */
    public inline fun toDouble(): Double = rawValue / SCALE.toDouble()

    /**
     * Rounds this [FixedDecimal] to the nearest integer away from zero (e.g., [roundUp] for
     * positive inputs and [roundDown] for negative inputs).
     */
    public inline fun roundAwayFromZero(): FixedDecimal =
        ofUnchecked(integerPart + fractionalPart.sign)

    /**
     * Rounds this [FixedDecimal] the nearest integer towards zero (e.g., [roundDown] for positive
     * inputs and [roundUp] for negative inputs).
     */
    public inline fun roundTowardsZero(): FixedDecimal = ofUnchecked(integerPart)

    /** Rounds this [FixedDecimal] to the nearest integer towards the specified value. */
    public inline fun roundTowards(other: Int): FixedDecimal = roundTowards(other.toLong())

    /** Rounds this [FixedDecimal] to the nearest integer towards the specified value. */
    public fun roundTowards(other: Long): FixedDecimal =
        when {
            other < this -> roundDown()
            other > this -> roundUp()
            else -> this
        }

    /** Rounds this [FixedDecimal] to the nearest integer away from the specified value. */
    public inline fun roundAwayFrom(other: Int): FixedDecimal = roundAwayFrom(other.toLong())

    /** Rounds this [FixedDecimal] to the nearest integer away from the specified value. */
    public fun roundAwayFrom(other: Long): FixedDecimal =
        when {
            other < this -> roundUp()
            other > this -> roundDown()
            else -> this
        }

    /** Rounds this [FixedDecimal] to the nearest integer towards positive infinity. */
    public fun roundUp(): FixedDecimal =
        when {
            sign < 0 -> roundTowardsZero()
            sign > 0 -> roundAwayFromZero()
            else -> this
        }

    /** Rounds this [FixedDecimal] to the nearest integer towards negative infinity. */
    public fun roundDown(): FixedDecimal =
        when {
            sign < 0 -> roundAwayFromZero()
            sign > 0 -> roundTowardsZero()
            else -> this
        }

    /**
     * Rounds this [FixedDecimal] towards the closest integer with ties rounded towards even
     * integer.
     */
    public fun round(): FixedDecimal {
        return when {
            fractionalPart == 0 -> this
            fractionalPart.absoluteValue < SCALE / 2 -> roundTowardsZero()
            fractionalPart.absoluteValue > SCALE / 2 -> roundAwayFromZero()
            integerPart % 2 == 0L -> roundTowardsZero()
            else -> roundAwayFromZero()
        }
    }

    /** Creates an [IntRange] from this [FixedDecimal] to the specified Byte value. */
    public inline operator fun rangeTo(other: Byte): IntRange = rangeTo(other.toInt())

    /** Creates an [IntRange] from this [FixedDecimal] to the specified Short value. */
    public inline operator fun rangeTo(other: Short): IntRange = rangeTo(other.toInt())

    /** Creates an [IntRange] from this [FixedDecimal] to the specified Int value. */
    public inline operator fun rangeTo(other: Int): IntRange =
        this.roundTowards(other).integerPart.toInt().rangeTo(other)

    /** Creates a [LongRange] from this [FixedDecimal] to the specified Long value. */
    public inline operator fun rangeTo(other: Long): LongRange =
        this.roundTowards(other).integerPart.rangeTo(other)

    /**
     * Creates an [IntRange] from this [FixedDecimal] until the specified Byte value (exclusive).
     */
    public inline operator fun rangeUntil(other: Byte): IntRange = rangeUntil(other.toInt())

    /**
     * Creates an [IntRange] from this [FixedDecimal] until the specified Short value (exclusive).
     */
    public inline operator fun rangeUntil(other: Short): IntRange = rangeUntil(other.toInt())

    /** Creates an [IntRange] from this [FixedDecimal] until the specified Int value (exclusive). */
    public inline operator fun rangeUntil(other: Int): IntRange =
        this.roundTowards(other).integerPart.toInt().rangeUntil(other)

    /**
     * Creates a [LongRange] from this [FixedDecimal] until the specified Long value (exclusive).
     */
    public inline operator fun rangeUntil(other: Long): LongRange =
        this.roundTowards(other).integerPart.rangeUntil(other)

    /** Compares this [FixedDecimal] with another FixedDecimal. */
    override fun compareTo(other: FixedDecimal): Int = rawValue.compareTo(other.rawValue)

    /** Compares this [FixedDecimal] with a [Byte] value. */
    public inline operator fun compareTo(other: Byte): Int = compareTo(other.toLong())

    /** Compares this [FixedDecimal] with a [Short] value. */
    public inline operator fun compareTo(other: Short): Int = compareTo(other.toLong())

    /** Compares this [FixedDecimal] with an [Int] value. */
    public inline operator fun compareTo(other: Int): Int = compareTo(other.toLong())

    /** Compares this [FixedDecimal] with a [Long] value. */
    public operator fun compareTo(other: Long): Int {
        val ret = integerPart.compareTo(other)
        return when {
            ret != 0 -> ret
            fractionalPart == 0 -> 0
            else -> fractionalPart.compareTo(0)
        }
    }

    /** Compares this [FixedDecimal] with a [Float] value. */
    public inline operator fun compareTo(other: Float): Int = compareTo(other.toDouble())

    /** Compares this [FixedDecimal] with a [Double] value. */
    public operator fun compareTo(other: Double): Int {
        val ret = integerPart.compareTo(other)
        return when {
            ret != 0 -> ret
            else -> fractionalPart.compareTo(other - other.toLong())
        }
    }

    /** Provides constants and factory methods for FixedDecimal values. */
    public companion object Companion {
        /** The minimum possible FixedDecimal value. */
        public val MinValue: FixedDecimal = FixedDecimal(Long.MIN_VALUE)

        /** The maximum possible FixedDecimal value. */
        public val MaxValue: FixedDecimal = FixedDecimal(Long.MAX_VALUE)

        /** The scale factor used to store fractional parts (10,000). */
        public const val SCALE: Int = 10000

        /** The number of decimal places supported by this [FixedDecimal] implementation. */
        public const val DECIMAL_PLACES: Int = 4

        internal val IntegerPartRange = MinValue.integerPart..MaxValue.integerPart

        internal val FractionalPartRange = (-SCALE + 1)..<SCALE

        /**
         * Parses a string representation of a decimal number into a [FixedDecimal].
         *
         * @throws NumberFormatException if the string is not a valid representation of a decimal
         *   number.
         */
        public fun parse(input: String): FixedDecimal {
            val parts = input.split('.')
            return when (parts.size) {
                1 -> ofUnchecked(integerPart = parts[0].toLong())
                2 -> {
                    ofUnchecked(
                        integerPart =
                            if (parts[0].isEmpty() && parts[1].isNotEmpty()) 0
                            else parts[0].toLong(),
                        fractionalPart =
                            ("0.${parts[1]}".toDouble() * SCALE).roundToInt() *
                                if (parts[0].startsWith("-")) -1 else 1,
                    )
                }
                else -> throw NumberFormatException("Invalid input: $input")
            }
        }

        @PublishedApi
        internal inline fun ofUnchecked(integerPart: Long, fractionalPart: Int = 0): FixedDecimal =
            FixedDecimal(integerPart * SCALE + fractionalPart)

        /**
         * Creates a [FixedDecimal] from integer and fractional parts with validation.
         *
         * Example:
         * ```
         * val d = FixedDecimal.of(5, 6700) // creates 5.6700
         * val e = FixedDecimal.of(5, 67) // creates 5.0067
         * ```
         *
         * @param integerPart The integer part of the decimal number. Must fit in a [Long] when
         *   multiplied by 10,000.
         * @param fractionalPart The fractional part multiplied by 10,000. Must be in the range
         *   -9999..9999. May not have the opposite sign of [integerPart] (e.g., both are positive,
         *   both are negative, or one or both are zero).
         * @throws IllegalArgumentException if [integerPart] or [fractionalPart] is outside the
         *   valid range, or if [integerPart] and [fractionalPart] have opposite signs.
         */
        public fun of(integerPart: Long, fractionalPart: Int = 0): FixedDecimal {
            require(integerPart in IntegerPartRange) {
                "Integer part must be in the range $IntegerPartRange"
            }
            require(fractionalPart in FractionalPartRange) {
                "Fractional part must be in the range $FractionalPartRange"
            }
            require(fractionalPart.sign * integerPart.sign != -1) {
                "Fractional part sign must not be opposite to integer part sign"
            }
            return ofUnchecked(integerPart, fractionalPart)
        }
    }
}

/** Converts this [Byte] to a [FixedDecimal]. */
public inline fun Byte.toFixedDecimal(): FixedDecimal = toLong().toFixedDecimal()

/** Converts this [Short] to a [FixedDecimal]. */
public inline fun Short.toFixedDecimal(): FixedDecimal = toLong().toFixedDecimal()

/** Converts this [Int] to a [FixedDecimal]. */
public inline fun Int.toFixedDecimal(): FixedDecimal = toLong().toFixedDecimal()

/** Converts this [Long] to a [FixedDecimal]. */
public inline fun Long.toFixedDecimal(): FixedDecimal = FixedDecimal.ofUnchecked(this)

/** Converts this [Float] to a [FixedDecimal]. */
public inline fun Float.toFixedDecimal(): FixedDecimal = toDouble().toFixedDecimal()

/** Converts this [Double] to a [FixedDecimal]. */
public inline fun Double.toFixedDecimal(): FixedDecimal =
    FixedDecimal.ofUnchecked(
        integerPart = toLong(),
        fractionalPart = ((this - toLong()) * FixedDecimal.SCALE).roundToInt(),
    )

/** Parses this String as a [FixedDecimal]. */
public inline fun String.toFixedDecimal(): FixedDecimal = FixedDecimal.parse(this)

/** Adds a [FixedDecimal] to this [Byte] and returns the result as a [FixedDecimal]. */
public inline operator fun Byte.plus(other: FixedDecimal): FixedDecimal = toLong() + other

/** Adds a [FixedDecimal] to this [Short] and returns the result as a [FixedDecimal]. */
public inline operator fun Short.plus(other: FixedDecimal): FixedDecimal = toLong() + other

/** Adds a [FixedDecimal] to this [Int] and returns the result as a [FixedDecimal]. */
public inline operator fun Int.plus(other: FixedDecimal): FixedDecimal = toLong() + other

/** Adds a [FixedDecimal] to this [Long] and returns the result as a [FixedDecimal]. */
public inline operator fun Long.plus(other: FixedDecimal): FixedDecimal = toFixedDecimal() + other

/** Adds a [FixedDecimal] to this [Float] and returns the result as a [Double]. */
public inline operator fun Float.plus(other: FixedDecimal): Double = toDouble() + other

/** Adds a [FixedDecimal] to this [Double] and returns the result as a [Double]. */
public inline operator fun Double.plus(other: FixedDecimal): Double = this + other.toDouble()

/** Subtracts a [FixedDecimal] from this [Byte] and returns the result as a [FixedDecimal]. */
public inline operator fun Byte.minus(other: FixedDecimal): FixedDecimal = toLong() - other

/** Subtracts a [FixedDecimal] from this [Short] and returns the result as a [FixedDecimal]. */
public inline operator fun Short.minus(other: FixedDecimal): FixedDecimal = toLong() - other

/** Subtracts a [FixedDecimal] from this [Int] and returns the result as a [FixedDecimal]. */
public inline operator fun Int.minus(other: FixedDecimal): FixedDecimal = toLong() - other

/** Subtracts a [FixedDecimal] from this [Long] and returns the result as a [FixedDecimal]. */
public inline operator fun Long.minus(other: FixedDecimal): FixedDecimal = toFixedDecimal() - other

/** Subtracts a [FixedDecimal] from this [Float] and returns the result as a [Double]. */
public inline operator fun Float.minus(other: FixedDecimal): Double = this - other.toDouble()

/** Subtracts a [FixedDecimal] from this [Double] and returns the result as a [Double]. */
public inline operator fun Double.minus(other: FixedDecimal): Double = this - other.toDouble()

/** Multiplies this [Byte] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Byte.times(other: FixedDecimal): FixedDecimal = toLong() * other

/** Multiplies this [Short] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Short.times(other: FixedDecimal): FixedDecimal = toLong() * other

/** Multiplies this [Int] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Int.times(other: FixedDecimal): FixedDecimal = toLong() * other

/** Multiplies this [Long] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Long.times(other: FixedDecimal): FixedDecimal = toFixedDecimal() * other

/** Multiplies this [Float] by a [FixedDecimal] and returns the result as a [Double]. */
public inline operator fun Float.times(other: FixedDecimal): Double = this * other.toDouble()

/** Multiplies this [Double] by a [FixedDecimal] and returns the result as a [Double]. */
public inline operator fun Double.times(other: FixedDecimal): Double = this * other.toDouble()

/** Divides this [Byte] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Byte.div(other: FixedDecimal): FixedDecimal = toLong() / other

/** Divides this [Short] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Short.div(other: FixedDecimal): FixedDecimal = toLong() / other

/** Divides this [Int] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Int.div(other: FixedDecimal): FixedDecimal = toLong() / other

/** Divides this [Long] by a [FixedDecimal] and returns the result as a [FixedDecimal]. */
public inline operator fun Long.div(other: FixedDecimal): FixedDecimal = toFixedDecimal() / other

/** Divides this [Float] by a [FixedDecimal] and returns the result as a [Double]. */
public inline operator fun Float.div(other: FixedDecimal): Double = toDouble() / other

/** Divides this [Double] by a [FixedDecimal] and returns the result as a [Double]. */
public inline operator fun Double.div(other: FixedDecimal): Double = this / other.toDouble()

/** Compares this [Byte] with a [FixedDecimal]. */
public inline operator fun Byte.compareTo(other: FixedDecimal): Int = toLong().compareTo(other)

/** Compares this [Short] with a [FixedDecimal]. */
public inline operator fun Short.compareTo(other: FixedDecimal): Int = toLong().compareTo(other)

/** Compares this [Int] with a [FixedDecimal]. */
public inline operator fun Int.compareTo(other: FixedDecimal): Int = toLong().compareTo(other)

/** Compares this [Long] with a [FixedDecimal]. */
public inline operator fun Long.compareTo(other: FixedDecimal): Int =
    toFixedDecimal().compareTo(other)

/** Compares this [Float] with a [FixedDecimal]. */
public inline operator fun Float.compareTo(other: FixedDecimal): Int = toDouble().compareTo(other)

/** Compares this [Double] with a [FixedDecimal]. */
public inline operator fun Double.compareTo(other: FixedDecimal): Int =
    toFixedDecimal().compareTo(other)

/**
 * Creates an [IntRange] from this [Byte] to the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Byte.rangeTo(other: FixedDecimal): IntRange = toInt().rangeTo(other)

/**
 * Creates an [IntRange] from this [Short] to the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Short.rangeTo(other: FixedDecimal): IntRange = toInt().rangeTo(other)

/**
 * Creates an [IntRange] from this [Int] to the specified [FixedDecimal] (exclusive of upper bound).
 */
public inline operator fun Int.rangeTo(other: FixedDecimal): IntRange =
    rangeTo(other.roundTowards(this).integerPart.toInt())

/**
 * Creates a [LongRange] from this [Long] to the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Long.rangeTo(other: FixedDecimal): LongRange =
    rangeTo(other.roundTowards(this).integerPart)

/**
 * Creates an [IntRange] from this [Byte] until the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Byte.rangeUntil(other: FixedDecimal): IntRange =
    toInt().rangeUntil(other)

/**
 * Creates an [IntRange] from this [Short] until the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Short.rangeUntil(other: FixedDecimal): IntRange =
    toInt().rangeUntil(other)

/**
 * Creates an [IntRange] from this [Int] until the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Int.rangeUntil(other: FixedDecimal): IntRange =
    rangeUntil(other.roundAwayFrom(this).integerPart.toInt())

/**
 * Creates a [LongRange] from this [Long] until the specified [FixedDecimal] (exclusive of upper
 * bound).
 */
public inline operator fun Long.rangeUntil(other: FixedDecimal): LongRange =
    rangeUntil(other.roundAwayFrom(this).integerPart)
