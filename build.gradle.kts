plugins {
    kotlin("jvm") version "2.5.0"
    id("com.google.cloud.tools.jib") version "3.5.6"
}

group = "me.centralhardware"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://nexus.inmo.dev/repository/maven-releases") }
        filter { includeGroup("dev.inmo") }
    }
    maven("https://jitpack.io")
}

dependencies {
    implementation("com.github.centralhardware:ktgbotapi-commons:9f24505bc9")
    implementation("org.postgresql:postgresql:42.7.15")
    implementation("org.flywaydb:flyway-core:13.13.0")
    runtimeOnly("org.flywaydb:flyway-database-postgresql:13.14.0")
    implementation("com.github.seratch:kotliquery:1.9.1")
    implementation("com.zaxxer:HikariCP:7.1.0")

    testImplementation(kotlin("test"))
    testImplementation("org.junit.jupiter:junit-jupiter-api:6.1.3")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:6.1.3")
}

tasks.test {
    useJUnitPlatform()
}

jib {
    from {
        image = System.getenv("JIB_FROM_IMAGE") ?: "eclipse-temurin:24-jre"
    }
    to {
    }
    container {
        mainClass = "me.centralhardware.znatoki.studyRussianBot.MainKt"
        // /health, served by ktgbotapi-commons
        ports = listOf("8081")
        jvmFlags = listOf("-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0")
        creationTime = "USE_CURRENT_TIMESTAMP"
        labels = mapOf(
            "org.opencontainers.image.source" to (System.getenv("GITHUB_SERVER_URL")?.let { server ->
                val repo = System.getenv("GITHUB_REPOSITORY")
                if (repo != null) "$server/$repo" else ""
            } ?: ""),
            "org.opencontainers.image.revision" to (System.getenv("GITHUB_SHA") ?: "")
        )
        user = "10001"
    }
}