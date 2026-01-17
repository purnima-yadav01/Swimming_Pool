plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.kapt)
    alias(libs.plugins.hilt.android)
}

android {
    namespace = "com.swimming.pool"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.swimming.pool"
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
                getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro"
            )
            buildConfigField("boolean", "IS_DEBUG", "false")
            buildConfigField("String", "API_KEY", "\"AndroidJUnit4AndroidJUnit4\"")
        }
        debug {
            buildConfigField("boolean", "IS_DEBUG", "true")
            buildConfigField("String", "API_KEY", "\"http://192.168.1.73/pool/api/\"")
            buildConfigField(
                "String", "IMAGE_KEY", "\"http://192.168.1.73/pool/public/uploads/homeowners/\""
            )
        }
    }

    compileOptions {

        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
        freeCompilerArgs += "-opt-in=kotlinx.coroutines.ExperimentalCoroutinesApi"
    }

    buildFeatures {
        buildConfig = true
        viewBinding = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.lifecycle.livedata.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.navigation.fragment.ktx)
    implementation(libs.androidx.navigation.ui.ktx)
    implementation(libs.androidx.legacy.support.v4)
    implementation(libs.androidx.fragment.ktx)
    implementation(libs.androidx.ui.graphics)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    implementation(libs.glide)
    implementation(libs.pinview)

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)

    implementation(libs.mpandroidchart)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.converter.gson)
    implementation(libs.logging.interceptor)

    implementation(libs.retrofit.converter.moshi)
    implementation(libs.retrofit.converter.scalars)


    // Dagger Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    /* Alert dependency*/
    implementation(libs.kalertdialog)
    implementation(libs.progressx)

    // New Dependency
    implementation(libs.security.crypto.ktx)
    implementation(libs.annotation.androidx)

    // New Gson
    implementation(libs.dexter)
    implementation(libs.gson)

    // Coroutines
    implementation(libs.coroutines)
    implementation(libs.work)

    // using viewModels import
    implementation(libs.navigation.fragment)
    implementation(libs.navigation.ui)
    implementation(libs.fragment)

    // CircleImageView
    implementation(libs.circleimageview)


    implementation("com.squareup.okhttp3:okhttp:4.11.0")

    // Glide
    implementation("com.github.bumptech.glide:glide:4.15.1")

}

