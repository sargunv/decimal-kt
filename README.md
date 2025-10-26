# Decimal-kt

[![Maven Central Version](https://img.shields.io/maven-central/v/dev.sargunv.decimal/decimal?label=Maven)](https://central.sonatype.com/artifact/dev.sargunv.decimal/decimal)
[![License](https://img.shields.io/github/license/sargunv/decimal-kt?label=License)](https://github.com/sargunv/decimal-kt/blob/main/LICENSE)
[![Kotlin Version](https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2Fsargunv%2Fdecimal-kt%2Frefs%2Fheads%2Fmain%2Fgradle%2Flibs.versions.toml&query=versions.kotlin&prefix=v&logo=kotlin&label=Kotlin)](./gradle/libs.versions.toml)
[![Documentation](https://img.shields.io/badge/Documentation-blue?logo=MaterialForMkDocs&logoColor=white)](https://code.sargunv.dev/decimal-kt/)
[![API Reference](https://img.shields.io/badge/API_Reference-blue?logo=Kotlin&logoColor=white)](https://code.sargunv.dev/decimal-kt/api/)

## Introduction

Decimal-kt is a Kotlin Multiplatform library that provides utilities for decimal
arithmetic.

Features:

- `FixedDecimal` type for fixed-point decimal arithmetic suitable for currency
  amounts.
- Multiplatform support for JVM, JS, Native, and WASM targets.

## Getting Started

Add the dependency to your project:

```kotlin
dependencies {
    implementation("dev.sargunv.decimal:decimal:VERSION")
}
```

See the [project site](https://code.sargunv.dev/decimal-kt/) for more info and
examples.
