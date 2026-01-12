plugins {
    alias(libs.plugins.kotlinMultiplatform)
    id("dev.nektom.serial")
}

dependencies {
}

kotlin {
    jvmToolchain(21)
    jvm()


    sourceSets {
        commonMain.dependencies {
            api(projects.core)
        }
    }
}

