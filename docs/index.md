# Decimal for Kotlin

Decimal-kt is a Kotlin Multiplatform library that provides utilities for decimal
arithmetic.

## Features

- `FixedDecimal` type for fixed-point decimal arithmetic at four decimal places
  of precision
- Multiplatform support for JVM, JS, Native, and WASM targets

## Overview

`FixedDecimal` is a value class that internally stores decimal numbers as a
`Long` with exactly four decimal places of precision. This approach eliminates
the rounding errors common with floating-point arithmetic, making it suitable
for precisely representing currency amounts.

```kotlin
// Prints "3.5199999999999996"
println(("4.52".toDouble() - 1).toString())

// Prints "3.52"
println(("4.52".toFixedDecimal() - 1).toString())
```

## Basic Usage

```kotlin
// Create a FixedDecimal from its parts
val a = FixedDecimal.of(integerPart = 12, fractionalPart = 3400)
println(a) // Prints "12.34"

// Create a FixedDecimal from a String
val b = "43.1212".toFixedDecimal()
println(b) // Prints "43.1212"

// Do any arithmetic with FixedDecimals
val c = a + b
println(c) // Prints "55.4612"
```

## Installation

Add the dependency to your `build.gradle.kts`:

```kotlin
dependencies {
    implementation("dev.sargunv.decimal:decimal:{{ gradle.project_version }}")
}
```

## Next Steps

- Browse the [API Reference](api/index.html) for detailed documentation
