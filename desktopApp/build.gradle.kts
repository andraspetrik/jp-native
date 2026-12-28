plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.compose.multiplatform)
}

kotlin {
    jvmToolchain(21)
}

dependencies {
    implementation(project(":ui"))
    implementation(libs.compose.ui)
}

compose.desktop {
    application {
        mainClass = "io.github.andraspetrik.jpnative.MainKt"
    }
}
