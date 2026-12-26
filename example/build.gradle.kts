plugins {
    java
}

version = "1.0.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

// Everything the servers bring along. compileOnly: a copy inside the plugin jar would hide the server's own classes.
val provided = files("../api/bancho-plugin-api.jar", "../api/lazer-plugin-api.jar", "../api/koneko-plugin-api.jar")
val libraries = listOf(
    "org.pf4j:pf4j:3.13.0",
    "io.javalin:javalin:7.2.2",
    "com.fasterxml.jackson.core:jackson-databind:2.18.2",
    "org.slf4j:slf4j-api:2.0.17",
)

dependencies {
    compileOnly(provided)
    testImplementation(provided)
    libraries.forEach {
        compileOnly(it)
        testImplementation(it)
    }
    // Writes META-INF/extensions.idx, which is how the servers find the @Extension classes.
    annotationProcessor("org.pf4j:pf4j:3.13.0")

    testImplementation("org.junit.jupiter:junit-jupiter:5.14.2")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.jar {
    manifest {
        attributes(
            "Plugin-Id" to project.name,
            "Plugin-Version" to project.version,
            "Plugin-Provider" to "OpenBancho",
            "OpenBancho-Api" to "1",
        )
    }
}

tasks.test {
    useJUnitPlatform()
}
