plugins {
    kotlin("jvm") version "2.1.10"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.github.oshi:oshi-core:6.4.10")

}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(21)
}