plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("kapt") version "2.2.21"
}

group = "dev.nektom.serial"
version = "0.0.1"


repositories {
    mavenLocal()
    mavenCentral()
    maven("https://maven.google.com")
    maven("https://plugins.gradle.org/m2/")
    google()
}

val autoService = "1.1.1"
dependencies {
    compileOnly("com.google.auto.service:auto-service:${autoService}")
    kapt("com.google.auto.service:auto-service:$autoService")

    compileOnly("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.2.21")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}