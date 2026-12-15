plugins {
    kotlin("jvm") version "2.5.0"
    java
    id("com.intershop.gradle.javacc") version "7.0.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))
}

kotlin {
    jvmToolchain(25)
}

javacc {
    // configuration container for all javacc configurations
    configs {
        register("y2021day18") {
            inputFile = file("src/main/javacc/y2021/day18/SnailFishNumberParser.jj")
            packageName = "y2021.day18"
            lookahead = 2
        }
    }
}