plugins {
         id("com.android.application")
         id("org.jetbrains.kotlin.android")
     }

     android {
         namespace = "com.sonatrach.gnl1zmanager"
         compileSdk = 33 // Downgraded to match AGP 7.4.2

         defaultConfig {
             applicationId = "com.sonatrach.gnl1zmanager"
             minSdk = 24
             targetSdk = 33
             versionCode = 1
             versionName = "1.0"
         }

         buildTypes {
             release {
                 isMinifyEnabled = false
             }
         }

         compileOptions {
             sourceCompatibility = JavaVersion.VERSION_1_8
             targetCompatibility = JavaVersion.VERSION_1_8
         }

         kotlinOptions {
             jvmTarget = "1.8"
         }

         sourceSets {
             getByName("main") {
                 assets.srcDirs("src/main/assets")
             }
         }
     }

     dependencies {
         implementation("androidx.core:core-ktx:1.9.0") // Pegged to a compatible version
         implementation("androidx.appcompat:appcompat:1.6.1")
         implementation("com.google.android.material:material:1.9.0")
         implementation("androidx.recyclerview:recyclerview:1.3.0") // Pegged
     }