plugins {
    java
    pmd
    id("xyz.jpenilla.run-paper") version "3.1.0"
    id("com.diffplug.spotless") version "8.11.0"
}

group = "de.jmc.rina"
version = "0.1.0"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(25))
}

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") { name = "papermc" }
}

// Format-Checker: `./gradlew spotlessCheck` prüft, `./gradlew spotlessApply` formatiert.
// spotlessCheck hängt automatisch an `./gradlew check`.
spotless {
    java {
        palantirJavaFormat("2.103.0")
        removeUnusedImports()
        trimTrailingWhitespace()
        endWithNewline()
    }
    kotlinGradle {
        target("*.gradle.kts")
        trimTrailingWhitespace()
        endWithNewline()
    }
}

// Linter: `./gradlew pmdMain pmdTest` (läuft auch bei `./gradlew check`).
pmd {
    toolVersion = "7.29.0"
    ruleSetFiles = files("config/pmd/ruleset.xml")
    ruleSets = listOf() // nur unsere eigene Regeldatei verwenden
    isConsoleOutput = true
}

val mockitoAgent = configurations.create("mockitoAgent")

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.252-stable")

    testImplementation("io.papermc.paper:paper-api:26.3.build.252-stable")
    testImplementation("org.mockbukkit.mockbukkit:mockbukkit-v26.3:4.119.0")

    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation("org.mockito:mockito-core:5.23.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.23.0")
    mockitoAgent("org.mockito:mockito-core:5.23.0") { isTransitive = false }
}

tasks {
    test {
        useJUnitPlatform()
        jvmArgs("-javaagent:${mockitoAgent.asPath}")
    }

    processResources {
        val props = mapOf("version" to project.version)
        inputs.properties(props)
        filesMatching("plugin.yml") { expand(props) }
    }

    runServer {
        minecraftVersion("26.3")
    }

    // Commit-Checker lokal aktivieren: Git nutzt danach die Hooks aus .githooks/
    register<Exec>("installGitHooks") {
        group = "git"
        description = "Aktiviert die Git-Hooks aus .githooks/ für diesen Klon."
        commandLine("git", "config", "core.hooksPath", ".githooks")
    }
}
