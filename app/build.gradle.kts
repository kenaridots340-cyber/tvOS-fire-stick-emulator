plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }

android {
    namespace = "com.kenari.tvos27"
    compileSdk = 35
    defaultConfig { applicationId = "com.kenari.tvos27"; minSdk = 23; targetSdk = 35; versionCode = 2702; versionName = "27.2" }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    splits { abi { isEnable = true; reset(); include("arm64-v8a"); isUniversalApk = true } }
    buildTypes { release { isMinifyEnabled = false; signingConfig = signingConfigs.getByName("debug") } }
    lint { abortOnError = false }
}
dependencies { implementation("androidx.appcompat:appcompat:1.7.0") }
