plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.example.ac_openstreetmap_28_10"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.ac_openstreetmap_28_10"
        minSdk = 24
        targetSdk = 36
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    
    // Fragment support
    implementation("androidx.fragment:fragment:1.8.0")
    
    // osmdroid para OpenStreetMap
    implementation("org.osmdroid:osmdroid-android:6.1.20")
    
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
}