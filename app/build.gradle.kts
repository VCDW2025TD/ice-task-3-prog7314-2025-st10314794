plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)

    //added plugins
    id("org.jetbrains.kotlin.kapt")
    // Add the Google services Gradle plugin
//    id("com.google.gms.google-services")

}

android {
    namespace = "com.example.memestreamquatro"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.memestreamquatro"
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
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)


    //added dependencies below

    //Room
    //Note: had one issue that prevented be from even running this app
    // solved how? upgrading room dependencieslkehdlkeanjedfjlenfjlewn
    implementation("androidx.room:room-runtime:2.8.0")
    kapt("androidx.room:room-compiler:2.8.0")
    implementation ("androidx.room:room-ktx:2.8.0")

    //Moshi
    implementation ("com.squareup.moshi:moshi-kotlin:1.14.0")

    //Retrofit
    implementation ("com.squareup.retrofit2:retrofit:2.9.0")

    //Gson
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")

    //Glide
    implementation ("com.github.bumptech.glide:glide:4.16.0")
    implementation ("com.github.bumptech.glide:gifdecoder:4.16.0")
}