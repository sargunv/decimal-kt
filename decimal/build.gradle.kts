plugins { id("published-library") }

kotlin {
    sourceSets {
        commonMain.dependencies {}
        commonTest.dependencies {}
    }
}

mavenPublishing {
    pom {
        name = "Decimal for Kotlin"
        description = "Kotlin Multiplatform utilities for decimal arithmetic."
    }
}
