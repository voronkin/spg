plugins {
    kotlin("jvm") version "2.2.21"
}

group = "com.voronkin"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.microsoft.playwright:playwright:1.49.0") // Use the latest version
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}