
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.cyberbruder.nexora"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.cyberbruder.nexora"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.12.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
}

// Os arquivos web ficam só na raiz do repositório e são copiados no build.
val webAssetsDir = layout.buildDirectory.dir("generated/webAssets")

val copyWebAssets = tasks.register<Copy>("copyWebAssets") {
    from(rootProject.projectDir.parentFile) {
        include("index.html", "sw.js", "manifest.webmanifest", "nexora-*.png")
    }
    into(webAssetsDir.map { it.dir("assets") })
}

android.sourceSets.getByName("main").assets.srcDir(webAssetsDir.get().asFile)

tasks.named("preBuild") {
    dependsOn(copyWebAssets)
}
