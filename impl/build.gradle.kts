plugins {
    kotlin("jvm") version "2.2.20"
}

group = "ru.draen.example"
version = "1.0-SNAPSHOT"

dependencies {
    implementation("net.java.dev.jna:jna:5.14.0")
}

tasks.register<Exec>("buildRustJvm") {
    workingDir = file("../rust")
    commandLine("cargo", "build", "--release")
}

tasks.register<Exec>("generateRustBindings") {
    dependsOn("buildRustJvm")
    var bDir = layout.buildDirectory.dir("generated/source/uniffi/java").get()
    workingDir = file("../rust")
    commandLine("cargo", "run", "-r", "-p", "libsl-bindgen", "generate", "--library", layout.projectDirectory.dir("../rust/target/release/liblibsl_bindings.so"),
        "--language", "kotlin", "--out-dir", bDir)
}

tasks.named<ProcessResources>("processResources") {
    dependsOn("buildRustJvm")
    dependsOn("generateRustBindings")
    from("../rust/target/release/") {
        include("*.so", "*.dylib", "*.dll")
        into("linux-x86-64") // Accessible via ClassLoader inside Kotlin JVM
    }
}

kotlin {
    jvmToolchain(21)
    sourceSets.main {
        kotlin.srcDir(layout.buildDirectory.dir("generated/source/uniffi/java"))
    }

}