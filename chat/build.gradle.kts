plugins {
    id("java-library")
    id("chirp.spring-boot-service")
    kotlin("plugin.jpa")
}

group = "org.emanuela"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation(projects.common)
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}