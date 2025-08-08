plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.ascentdev.myrfidreader"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ascentdev.myrfidreader"
        minSdk = 29
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures{
        viewBinding = true
        buildConfig = true
    }

}

//repositories {
//    flatDir {
//        dirs("libs")
//    }
//}


dependencies {
    //implementation(name = "rfid.reader.api", ext = "aar")
    implementation(files("libs/rfid.reader.api.aar"))
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}