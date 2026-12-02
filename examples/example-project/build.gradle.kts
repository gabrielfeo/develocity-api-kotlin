plugins {
    kotlin("jvm") version "2.5.0"
    application
}

application {
    mainClass = "com.gabrielfeo.develocity.api.example.MainKt"
}

dependencies {
    implementation("com.gabrielfeo:develocity-api-kotlin:2026.2.0")
}

repositories {
    mavenCentral()
}
