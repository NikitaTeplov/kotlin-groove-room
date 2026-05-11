plugins {
    kotlin("multiplatform") version "2.0.21"
    id("io.ktor.plugin") version "3.0.3"
}

group = "com.nikitateplov.groove"
version = "1.0.0"

val ktorVersion = "3.0.3"

kotlin {
    jvmToolchain(17)

    jvm()

    js(IR) {
        browser {
            commonWebpackConfig {
                outputFileName = "kotlin-groove-room.js"
            }
        }
        binaries.executable()
    }

    sourceSets {
        val jvmMain by getting {
            dependencies {
                implementation("io.ktor:ktor-server-core-jvm:$ktorVersion")
                implementation("io.ktor:ktor-server-netty-jvm:$ktorVersion")
                implementation("io.ktor:ktor-server-html-builder-jvm:$ktorVersion")
                implementation("ch.qos.logback:logback-classic:1.5.12")
            }
        }
        val jsMain by getting
    }
}
