
buildscript {
    dependencies {
        classpath(libs.gradle)

                classpath(libs.google.services)
                classpath(libs.firebase.crashlytics.gradle)
                classpath(libs.perf.plugin)
    }
}

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.google.services) apply false
    alias(libs.plugins.firebase.crashlytics) apply false
    alias(libs.plugins.firebase.perf) apply false
}

tasks.register("clean", Delete::class) {
    description = "clean"
    delete(rootProject.layout.buildDirectory.get())
}

subprojects {
    configurations.all {
        resolutionStrategy {
            force("org.jetbrains.kotlinx:kotlinx-metadata-jvm:${libs.versions.kotlin.get()}")
            force("org.jetbrains.kotlin:kotlin-metadata-jvm:${libs.versions.kotlin.get()}")
        }
    }
}
