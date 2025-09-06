plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.google.gms.google.services)
    alias(libs.plugins.google.firebase.crashlytics)
    alias(libs.plugins.hilt.android)
    alias(libs.plugins.devtools.ksp)
    alias(libs.plugins.kotlin.kapt)
    id("kotlin-parcelize")
}

android {
    namespace = "uz.alisoft.office"
    compileSdk = 35

    defaultConfig {
        applicationId = "uz.alisoft.office"
        minSdk = 24
        targetSdk = 35
        versionCode = 7
        versionName = "1.0.5"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            isShrinkResources = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    applicationVariants.configureEach  {
        val variant = this
        outputs.configureEach {
            // APK faylini nomlash
            (this as com.android.build.gradle.internal.api.ApkVariantOutputImpl).apply {
                outputFileName = "wps-office-${variant.versionName}-${variant.versionCode}.apk"
            }
        }
    }
   
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
     /* sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8 */
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true
        buildConfig = true
    }


   /* key store password :wps_office
   *  key alias :key_wps_office
   *  key password :wps_office */

}

dependencies {
    implementation(libs.preference.ktx)
    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.lifecycle.livedata.ktx)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.navigation.fragment.ktx)
    implementation(libs.navigation.ui.ktx)
    implementation(project(":library"))
    implementation(project(":scan_qr"))
    implementation(project(":core:designsystem"))
    implementation(project(":data"))

    implementation("io.coil-kt:coil:1.4.0")
    implementation("com.github.Victor2018:easypermissions:v1.1.0")

    // Firebase BOM - hamma versiyalarni moslashtiradi
    implementation(platform("com.google.firebase:firebase-bom:33.1.2"))

    // Keyin faqat modul nomini yozasan, versiya yozilmaydi
    implementation("com.google.firebase:firebase-firestore")
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-messaging")
    implementation("com.google.firebase:firebase-analytics-ktx")
    implementation("com.google.firebase:firebase-crashlytics-ktx")

    /*implementation(libs.firebase.analytics)
    implementation(libs.firebase.crashlytics)
    implementation(libs.firebase.firestore.ktx){
        exclude(group = "com.google.firebase", module = "firebase-common")
    }*/
    // Hilt for testing
    // Dagger Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)
    //debugImplementation libs.hilt.android.testing
    //kaptAndroidTest libs.hilt.android.compiler

    // Room components
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)
    annotationProcessor(libs.room.compiler)

    // Paging Components
    implementation(libs.paging.runtime.ktx)
    implementation(libs.room.paging)
    testImplementation(libs.paging.common.ktx)

     /* Timber */
    implementation("com.jakewharton.timber:timber:5.0.1")
    /*{
        exclude module: "play-services-ads-identifier"
        exclude module: "play-services-measurement"
        exclude module: "play-services-measurement-sdk"
        exclude module: "play-services-measurement-api"
    }*/
    testImplementation(libs.junit)
    //androidTestImplementation(libs.junit)
    //androidTestImplementation(libs.espresso.core)
}