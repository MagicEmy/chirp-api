plugins {
    id("java-library")
    id("chirp.kotlin-common")
}

group = "org.emanuela"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    api(libs.jackson.module.kotlin)
    api(libs.kotlin.reflect)
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}