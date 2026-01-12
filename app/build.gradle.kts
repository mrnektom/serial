import kotlinx.benchmark.gradle.JvmBenchmarkTarget

plugins {
    // Apply the shared build logic from a convention plugin.
    // The shared code is located in `buildSrc/src/main/kotlin/kotlin-jvm.gradle.kts`.
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.kotlinSerialization)
    id("org.jetbrains.kotlinx.benchmark") version "0.4.15"
    kotlin("plugin.allopen") version "2.2.21"
}

kotlin {

}

dependencies {
    // Project "app" depends on project "utils". (Project paths are separated with ":", so ":utils" refers to the top-level "utils" project.)

//
    implementation(projects.utils)
    implementation(projects.json)

    implementation(libs.bundles.ktorClient)
    implementation(libs.kotlinxSerialization)
    implementation(ktorLibs.client.contentNegotiation)
    implementation(ktorLibs.client.cio)
    implementation(ktorLibs.serialization.kotlinx.cbor)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-cbor:1.10.0-RC")
    implementation("org.jetbrains.kotlinx:kotlinx-benchmark-runtime:0.4.15")
    implementation("tools.jackson.dataformat:jackson-dataformat-cbor:3.0.3")
}

//application {
//    // Define the Fully Qualified Name for the application main class
//    // (Note that Kotlin compiles `App.kt` to a class with FQN `com.example.app.AppKt`.)
//    mainClass = "dev.nektom.app.AppKt"
//}
benchmark {
    configurations {
        named("main") { // --> jvmBenchmark, jsBenchmark, <native target>Benchmark, benchmark
            iterations = 5 // number of iterations
            iterationTime = 1000
            iterationTimeUnit = "ms"
            advanced("jvmForks", 3)
        }
    }

    targets {
        register("main")

    }
}

allOpen {
    annotation("org.openjdk.jmh.annotations.State")
}