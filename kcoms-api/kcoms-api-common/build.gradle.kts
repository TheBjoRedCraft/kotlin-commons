plugins {
    kotlin("jvm") version "2.4.20"
}

dependencies {
    compileOnlyApi(libs.fastutil)
    compileOnlyApi("net.kyori:adventure-api:5.2.0")
    compileOnlyApi("net.kyori:adventure-text-logger-slf4j:5.2.0")
    compileOnlyApi("net.kyori:adventure-text-minimessage:5.2.0")

    api("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    api("org.slf4j:slf4j-api:2.0.20")

    api("com.github.ben-manes.caffeine:caffeine:3.1.8")
    api("com.sksamuel.aedile:aedile-core:2.0.3")
}