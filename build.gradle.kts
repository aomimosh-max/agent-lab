plugins {
    kotlin("jvm") version "2.0.21"
    application
}
repositories { mavenCentral() }
application { mainClass.set("MainKt") }
kotlin { jvmToolchain(17) }
