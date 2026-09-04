plugins {
    id("com.android.library")
}

android {
    namespace = "vegabobo.dsusideloader"
    compileSdk = 37

    defaultConfig {
        minSdk = 29
    }
    buildTypes {
        create("miniDebug"){}
    }
}

dependencies {
    implementation("dev.rikka.shizuku:api:_")
    implementation("dev.rikka.shizuku:provider:_")
}
