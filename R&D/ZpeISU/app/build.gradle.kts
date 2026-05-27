plugins {
    id("com.android.application")
}

android {
    namespace = "com.tech4lyf.zpeisu"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.tech4lyf.zpeisu"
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
//    implementation("implementation 'com.github.hannesa2:paho.mqtt.android:3.3.5'")
    implementation ("org.java-websocket:Java-WebSocket:1.5.2")
    implementation ("org.eclipse.paho:org.eclipse.paho.client.mqttv3:1.1.0")
    implementation ("org.eclipse.paho:org.eclipse.paho.android.service:1.1.1")
    implementation ("com.squareup.okhttp3:okhttp:4.9.0")
//    implementation(files("/Users/iamakashrajasingh/StudioProjects/ZpeISU/app/libs/org.eclipse.paho.client.mqttv3-1.2.5.jar"))

//    implementation("com.android.support:localbroadcastmanager:28.0.0")
    implementation("com.android.support:support-annotations:28.0.0")

    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}