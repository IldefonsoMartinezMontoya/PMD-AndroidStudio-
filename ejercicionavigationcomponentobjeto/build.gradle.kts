plugins {
    alias(libs.plugins.android.application)
    id("androidx.navigation.safeargs.kotlin") version "2.10.2"
    id("org.jetbrains.kotlin.plugin.parcelize") version "2.2.10"
}

val parcelizeCompiler = configurations.create("parcelizeCompiler") {
    isCanBeConsumed = false
    isCanBeResolved = true
}

android {
    namespace = "es.iesoretania.ejercicionavigationcomponentobjeto"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "es.iesoretania.ejercicionavigationcomponentobjeto"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.activity.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.material)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation("org.jetbrains.kotlin:kotlin-parcelize-runtime:2.2.10")
    parcelizeCompiler("org.jetbrains.kotlin:kotlin-parcelize-compiler:2.2.10")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    val parcelizeCompilerArgument = project.providers.provider {
        val compilerJar = parcelizeCompiler.files.single {
            it.name.startsWith("kotlin-parcelize-compiler-")
        }
        "-Xplugin=${compilerJar.absolutePath}"
    }
    compilerOptions.freeCompilerArgs.add(parcelizeCompilerArgument)
}
