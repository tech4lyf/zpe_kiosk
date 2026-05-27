plugins {
    id("com.android.application")
}

android {
    namespace = "com.tech4lyf.acceptor"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tech4lyf.acceptor"
        minSdk = 24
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
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation(files("/Users/iamakashrajasingh/StudioProjects/Acceptor/app/libs/sspcoms.jar"))
    implementation(files("/Users/iamakashrajasingh/StudioProjects/Acceptor/app/libs/d2xx.jar"))
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    implementation("com.github.felHR85:UsbSerial:6.1.0")


}