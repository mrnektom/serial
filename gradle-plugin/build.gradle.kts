plugins {
    kotlin("jvm") version "2.2.21"
    `java-gradle-plugin`

}

group = "dev.nektom"
version = "unspecified"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin-api:2.2.21")
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

gradlePlugin {
    plugins {
        create("simplePlugin") {
            id = "dev.nektom.serial"
            implementationClass = "dev.nektom.gradle.SerialSubplugin"
        }
    }
}