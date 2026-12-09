import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.Properties

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.roborazzi)
}

val versionPropsFile = if (rootProject.file("version.properties").exists()) {
  rootProject.file("version.properties")
} else if (project.file("version.properties").exists()) {
  project.file("version.properties")
} else {
  rootProject.file("version.properties")
}

val versionProps = Properties().apply {
  if (versionPropsFile.exists()) {
    FileInputStream(versionPropsFile).use { load(it) }
  } else {
    setProperty("versionCode", "3")
    setProperty("versionName", "1.0.2")
    setProperty("VERSION_CODE", "3")
    setProperty("VERSION_NAME", "1.0.2")
    FileOutputStream(versionPropsFile).use { store(it, "Initial version configuration") }
  }
}

val isReleaseBuild = gradle.startParameter.taskNames.any { name ->
  (name.contains("Release", ignoreCase = true) ||
   name.equals("bundle", ignoreCase = true) ||
   name.endsWith(":bundle", ignoreCase = true)) &&
  !name.contains("Test", ignoreCase = true) &&
  !name.contains("Lint", ignoreCase = true) &&
  !name.contains("Debug", ignoreCase = true)
}

val currentCode = (versionProps.getProperty("versionCode")
  ?: versionProps.getProperty("VERSION_CODE")
  ?: "3").trim().toIntOrNull() ?: 3

val currentName = (versionProps.getProperty("versionName")
  ?: versionProps.getProperty("VERSION_NAME")
  ?: "1.0.2").trim()

val appVersionCode: Int = if (isReleaseBuild) {
  val nextCode = currentCode + 1
  versionProps.setProperty("versionCode", nextCode.toString())
  versionProps.setProperty("VERSION_CODE", nextCode.toString())
  versionProps.setProperty("versionName", currentName)
  versionProps.setProperty("VERSION_NAME", currentName)
  FileOutputStream(versionPropsFile).use { out ->
    versionProps.store(out, "Auto-incremented by release build")
  }
  val secondaryPropsFile = if (versionPropsFile == rootProject.file("version.properties")) {
    project.file("version.properties")
  } else {
    rootProject.file("version.properties")
  }
  if (secondaryPropsFile.exists()) {
    FileOutputStream(secondaryPropsFile).use { out ->
      versionProps.store(out, "Auto-incremented by release build")
    }
  }
  nextCode
} else {
  currentCode
}

android {
  namespace = "com.example"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.aistudio.quiz4exam.wpxqmt"
    minSdk = 24
    targetSdk = 36
    versionCode = appVersionCode
    versionName = currentName

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    create("debugConfig") {
      storeFile = file("${rootDir}/debug.keystore")
      storePassword = "android"
      keyAlias = "androiddebugkey"
      keyPassword = "android"
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = true
      isShrinkResources = true
      isDebuggable = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      signingConfig = signingConfigs.getByName("release")
    }
    debug { signingConfig = signingConfigs.getByName("debugConfig") }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Unused AI SDKs, remote networking clients, and secrets tooling are commented out below
// to keep the APK lean, offline-first, and free of any API key exposure.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.core.splashscreen)
  implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  // implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  // implementation(libs.coil.compose)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  implementation(libs.moshi.kotlin)
  // implementation(libs.play.services.location)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  testImplementation(libs.roborazzi)
  testImplementation(libs.roborazzi.compose)
  testImplementation(libs.roborazzi.junit.rule)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  "ksp"(libs.moshi.kotlin.codegen)
}
