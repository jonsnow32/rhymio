plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.android)
}


val gitHash = execute("git", "rev-parse", "HEAD").take(7)
val gitCount = execute("git", "rev-list", "--count", "HEAD").toInt()
val version = "1.0.$gitCount"

android {
  namespace = "jonsnow.cloud.app.multipleadapter"
  compileSdk = 36

  defaultConfig {
    applicationId = "jonsnow.cloud.app.multipleadapter"
    minSdk = 24
    targetSdk = 36
    versionCode = gitCount
    versionName = "v${version}_$gitHash($gitCount)"
  }

  buildTypes {
    release {
      isMinifyEnabled = false
      proguardFiles(
        getDefaultProguardFile("proguard-android-optimize.txt"),
        "proguard-rules.pro"
      )
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  kotlinOptions {
    jvmTarget = "11"
  }
}

dependencies {
  implementation(libs.bundles.androidx)
}

fun execute(vararg command: String): String = providers.exec {
  commandLine(*command)
}.standardOutput.asText.get().trim()
