import org.gradle.api.GradleException
import org.gradle.api.tasks.testing.Test

plugins {
    java
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("io.rest-assured:rest-assured:5.5.0")
    testImplementation("org.hamcrest:hamcrest:2.2")

    testImplementation(platform("org.junit:junit-bom:5.11.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")

    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.named<Test>("test") {
    useJUnitPlatform()

    val keyProvider = providers.systemProperty("REQRES_API_KEY")
        .orElse(providers.environmentVariable("REQRES_API_KEY"))

    systemProperty("REQRES_API_KEY", keyProvider.orNull ?: "")

    doFirst {
        val key = keyProvider.orNull
        if (key.isNullOrBlank()) {
            throw GradleException(
                "REQRES_API_KEY is not set! Add VM option -DREQRES_API_KEY=... or env REQRES_API_KEY"
            )
        }
    }
}
