plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.touzpe"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.touzpe"
        minSdk = 24
        targetSdk = 32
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.9.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    //for the sdp app size
    //for the static the font fomily
    implementation("com.intuit.sdp:sdp-android:1.1.0")
    //for the banner
    implementation ("com.github.smarteist:autoimageslider:1.3.9")
    //show the image useing library
    implementation ("com.squareup.picasso:picasso:2.71828")
    //for the circulaer imageview
    implementation ("de.hdodenhof:circleimageview:3.1.0")


    implementation ("com.squareup.retrofit2:retrofit:2.5.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.3.0")
    implementation ("com.google.code.gson:gson:2.8.2")
    implementation ("com.squareup.retrofit2:converter-scalars:2.5.0")
    implementation ("com.squareup.okhttp3:logging-interceptor:4.9.0")
    //define the location depadancy
    implementation ("com.google.android.gms:play-services-location:18.0.0")
    implementation ("com.karumi:dexter:6.2.3")
    implementation ("com.github.ibrahimsn98:SmoothBottomBar:1.7")


    implementation ("com.airbnb.android:lottie:3.4.0")

    implementation ("com.theartofdev.edmodo:android-image-cropper:2.8.0")
}