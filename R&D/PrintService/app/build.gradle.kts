plugins {
    alias(libs.plugins.androidApplication)
}

android {
    namespace = "com.tech4lyf.printservice"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tech4lyf.printservice"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    implementation(files("/Users/iamakashrajasingh/StudioProjects/WiseasySDK/Demo/SDKDemo/wPOS_SDKDemo/app/libs/cortexdecodersdk-release.aar"))
    implementation(files("/Users/iamakashrajasingh/StudioProjects/WiseasySDK/Demo/SDKDemo/wPOS_SDKDemo/app/libs/SDK4BaseBinderV2.2.12.jar"))
}