plugins {
    `kotlin-dsl`
}

repositories {
    gradlePluginPortal()
    mavenCentral()
}

    dependencies {
        implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.2.21")
        implementation("org.jetbrains.kotlin.plugin.spring:org.jetbrains.kotlin.plugin.spring.gradle.plugin:2.2.21")
        implementation("org.springframework.boot:spring-boot-gradle-plugin:4.0.9")
        implementation("io.spring.dependency-management:io.spring.dependency-management.gradle.plugin:1.1.7")
        implementation("org.jetbrains.kotlin.plugin.jpa:org.jetbrains.kotlin.plugin.jpa.gradle.plugin:2.2.21")
    }
